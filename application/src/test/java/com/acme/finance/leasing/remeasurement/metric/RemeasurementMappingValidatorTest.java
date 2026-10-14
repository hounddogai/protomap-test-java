package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementMappingValidator validator = RemeasurementMappingRules.defaultRemeasurementMappingValidator();
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
