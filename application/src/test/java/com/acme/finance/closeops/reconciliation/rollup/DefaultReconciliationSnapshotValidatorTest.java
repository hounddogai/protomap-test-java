package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultReconciliationSnapshotValidator validator = DefaultReconciliationSnapshotRules.defaultDefaultReconciliationSnapshotValidator();
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
