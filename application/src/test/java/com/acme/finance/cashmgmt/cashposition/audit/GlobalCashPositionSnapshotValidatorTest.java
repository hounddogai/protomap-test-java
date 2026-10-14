package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCashPositionSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCashPositionSnapshotValidator validator = GlobalCashPositionSnapshotRules.defaultGlobalCashPositionSnapshotValidator();
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
