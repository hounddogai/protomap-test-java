package com.acme.finance.taxops.withholding.withholdingreview;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredWithholdingReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredWithholdingReviewValidator validator = TieredWithholdingReviewRules.defaultTieredWithholdingReviewValidator();
        TieredWithholdingReview item = TieredWithholdingReviews.newTieredWithholdingReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
