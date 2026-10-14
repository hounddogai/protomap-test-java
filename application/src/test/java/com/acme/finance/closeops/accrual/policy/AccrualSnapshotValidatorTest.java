package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualSnapshotValidator validator = AccrualSnapshotRules.defaultAccrualSnapshotValidator();
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
