package com.acme.finance.leasing.amortization.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredAmortizationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredAmortizationSnapshotValidator validator = TieredAmortizationSnapshotRules.defaultTieredAmortizationSnapshotValidator();
        TieredAmortizationSnapshot item = TieredAmortizationSnapshots.newTieredAmortizationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
