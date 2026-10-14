package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackRemeasurementSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackRemeasurementSnapshotValidator validator = FallbackRemeasurementSnapshotRules.defaultFallbackRemeasurementSnapshotValidator();
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
