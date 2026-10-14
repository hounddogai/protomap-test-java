package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredContractCycleAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        TieredContractCycleAmountRangeRule rule = new TieredContractCycleAmountRangeRule(5.0, 1543.3);
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("x", "y");
        item.setAmount(1544.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
