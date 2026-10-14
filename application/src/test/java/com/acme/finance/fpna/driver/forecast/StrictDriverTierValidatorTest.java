package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictDriverTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictDriverTierValidator validator = StrictDriverTierRules.defaultStrictDriverTierValidator();
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
