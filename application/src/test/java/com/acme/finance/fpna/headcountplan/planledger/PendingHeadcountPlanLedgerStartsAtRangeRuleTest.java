package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanLedgerStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        PendingHeadcountPlanLedgerStartsAtRangeRule rule = new PendingHeadcountPlanLedgerStartsAtRangeRule(80, 120);
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("x", "y");
        item.setStartsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
