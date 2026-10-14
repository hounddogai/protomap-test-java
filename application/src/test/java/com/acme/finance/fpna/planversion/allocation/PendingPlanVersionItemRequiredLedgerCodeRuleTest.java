package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingPlanVersionItemRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        PendingPlanVersionItemRequiredLedgerCodeRule rule = new PendingPlanVersionItemRequiredLedgerCodeRule("pending plan version item needs this field");
        PendingPlanVersionItem item = PendingPlanVersionItems.newPendingPlanVersionItem("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
