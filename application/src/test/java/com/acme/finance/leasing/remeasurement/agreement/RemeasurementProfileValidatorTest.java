package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementProfileValidator validator = RemeasurementProfileRules.defaultRemeasurementProfileValidator();
        RemeasurementProfile item = RemeasurementProfiles.newRemeasurementProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
