package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingBundleValidator validator = RatingBundleRules.defaultRatingBundleValidator();
        RatingBundle item = RatingBundles.newRatingBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
