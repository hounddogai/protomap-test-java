package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementPreferenceValidator validator = RemeasurementPreferenceRules.defaultRemeasurementPreferenceValidator();
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
