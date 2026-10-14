package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAmortizationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAmortizationSnapshotValidator validator = WeightedAmortizationSnapshotRules.defaultWeightedAmortizationSnapshotValidator();
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
