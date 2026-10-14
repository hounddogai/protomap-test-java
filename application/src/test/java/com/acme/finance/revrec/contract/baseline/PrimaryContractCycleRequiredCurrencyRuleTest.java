package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        PrimaryContractCycleRequiredCurrencyRule rule = new PrimaryContractCycleRequiredCurrencyRule("primary contract cycle needs a value");
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
