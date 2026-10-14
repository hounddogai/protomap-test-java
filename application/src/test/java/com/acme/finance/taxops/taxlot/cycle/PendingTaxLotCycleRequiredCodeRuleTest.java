package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingTaxLotCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingTaxLotCycleRequiredCodeRule rule = new PendingTaxLotCycleRequiredCodeRule("pending tax lot cycle needs an entry");
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
