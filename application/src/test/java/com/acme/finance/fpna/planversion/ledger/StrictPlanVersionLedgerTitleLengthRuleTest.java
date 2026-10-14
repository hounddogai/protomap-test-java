package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPlanVersionLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictPlanVersionLedgerTitleLengthRule rule = new StrictPlanVersionLedgerTitleLengthRule(16);
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
