package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractCycleExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        TieredContractCycleExternalRefLengthRule rule = new TieredContractCycleExternalRefLengthRule(16);
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("x", "y");
        item.setExternalRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
