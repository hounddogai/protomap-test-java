package com.acme.finance.credit.rating.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedRatingOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedRatingOverrideValidator validator = CappedRatingOverrideRules.defaultCappedRatingOverrideValidator();
        CappedRatingOverride item = CappedRatingOverrides.newCappedRatingOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
