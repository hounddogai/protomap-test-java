package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCashPositionSnapshotCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        GlobalCashPositionSnapshotCounterpartyLengthRule rule = new GlobalCashPositionSnapshotCounterpartyLengthRule(3600);
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("x", "y");
        item.setCounterparty("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
