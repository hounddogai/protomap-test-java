package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotCycleGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        PendingTaxLotCycleGlAccountLengthRule rule = new PendingTaxLotCycleGlAccountLengthRule(86400);
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("x", "y");
        item.setGlAccount("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
