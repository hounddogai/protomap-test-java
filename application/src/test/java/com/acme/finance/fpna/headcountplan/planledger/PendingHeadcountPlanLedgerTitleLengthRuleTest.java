package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PendingHeadcountPlanLedgerTitleLengthRule rule = new PendingHeadcountPlanLedgerTitleLengthRule(16);
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
