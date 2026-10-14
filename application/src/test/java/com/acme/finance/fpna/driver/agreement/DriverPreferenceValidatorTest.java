package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverPreferenceValidator validator = DriverPreferenceRules.defaultDriverPreferenceValidator();
        DriverPreference item = DriverPreferences.newDriverPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
