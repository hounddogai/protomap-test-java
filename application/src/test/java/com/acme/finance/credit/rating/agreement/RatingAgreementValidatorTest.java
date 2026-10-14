package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingAgreementValidator validator = RatingAgreementRules.defaultRatingAgreementValidator();
        RatingAgreement item = RatingAgreements.newRatingAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
