/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package utils

import base.SpecBase
import play.twirl.api.Html
import viewmodels.{AnswerRow, AnswerSection, RepeaterAnswerSection}

class SectionFormatterSpec extends SpecBase {

  "SectionFormatter" must {

    "throw NotImplementedError for a RepeaterAnswerSection" in {
      val section = RepeaterAnswerSection(
        headingKey = "heading",
        relevanceRow = AnswerRow("relevance", Html("answer"), None),
        rows = Seq.empty,
        addLinkKey = "add",
        addLinkUrl = "/add"
      )

      val error = intercept[NotImplementedError] {
        SectionFormatter.formatSections(Seq(section))(using messages)
      }

      error.getMessage mustEqual "Not used anywhere in code."
    }

    "format an AnswerSection" in {
      val section = AnswerSection(
        headingKey = None,
        rows = Seq(AnswerRow("answer.label", Html("Answer"), Some("/change")))
      )

      val result = SectionFormatter.formatSections(Seq(section))(using messages)

      result                                       must have size 1
      result.head.actions.value.items.head.href mustEqual "/change"
      result.head.actions.value.items.head.classes must include("change-link-0")
    }
  }

}
