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

package utils.print

import base.SpecBase
import pages.NationalInsuranceNumberPage
import play.twirl.api.Html

class AnswerRowConverterSpec extends SpecBase {

  "AnswerRowConverter" must {

    "format an existing string question" in {
      val answers = emptyUserAnswers
        .set(NationalInsuranceNumberPage, "Answer & result")
        .success
        .value

      val converter = injector.instanceOf[AnswerRowConverter]
      val result    = converter
        .bind(answers, "First Middle Last")
        .stringQuestion(
          NationalInsuranceNumberPage,
          "deceasedSettlor.nationalInsuranceNumber",
          Some("/change")
        )

      result.value.answer mustEqual Html("Answer &amp; result")
      result.value.changeUrl mustEqual Some("/change")
      result.value.label mustEqual messages(
        "deceasedSettlor.nationalInsuranceNumber.checkYourAnswersLabel",
        "First Middle Last"
      )
    }

    "return None when the string question is missing" in {
      val converter = injector.instanceOf[AnswerRowConverter]
      val result    = converter
        .bind(emptyUserAnswers, "First Middle Last")
        .stringQuestion(
          NationalInsuranceNumberPage,
          "deceasedSettlor.nationalInsuranceNumber",
          None
        )

      result mustEqual None
    }
  }

}
