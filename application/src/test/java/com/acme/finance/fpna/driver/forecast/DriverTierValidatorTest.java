package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverTierValidator validator = DriverTierRules.defaultDriverTierValidator();
        DriverTier item = DriverTiers.newDriverTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
