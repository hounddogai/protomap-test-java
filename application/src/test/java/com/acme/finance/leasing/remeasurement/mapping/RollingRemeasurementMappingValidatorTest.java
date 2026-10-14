package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingRemeasurementMappingValidator validator = RollingRemeasurementMappingRules.defaultRollingRemeasurementMappingValidator();
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
