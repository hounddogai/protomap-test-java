package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCashPositionSnapshotScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        GlobalCashPositionSnapshotScoreRangeRule rule = new GlobalCashPositionSnapshotScoreRangeRule(3.2, 284.1);
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("x", "y");
        item.setScore(285.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
