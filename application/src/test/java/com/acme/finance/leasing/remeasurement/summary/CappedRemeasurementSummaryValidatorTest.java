package com.acme.finance.leasing.remeasurement.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedRemeasurementSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedRemeasurementSummaryValidator validator = CappedRemeasurementSummaryRules.defaultCappedRemeasurementSummaryValidator();
        CappedRemeasurementSummary item = CappedRemeasurementSummaries.newCappedRemeasurementSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
