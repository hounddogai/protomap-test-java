package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractCycleRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        TieredContractCycleRequiredExternalRefRule rule = new TieredContractCycleRequiredExternalRefRule("tiered contract cycle needs this field");
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
