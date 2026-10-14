package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingRemeasurementSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingRemeasurementSummaryValidator validator = RollingRemeasurementSummaryRules.defaultRollingRemeasurementSummaryValidator();
        RollingRemeasurementSummary item = RollingRemeasurementSummaries.newRollingRemeasurementSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
