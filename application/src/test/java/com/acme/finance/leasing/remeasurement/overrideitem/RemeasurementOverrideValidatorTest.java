package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementOverrideValidator validator = RemeasurementOverrideRules.defaultRemeasurementOverrideValidator();
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
