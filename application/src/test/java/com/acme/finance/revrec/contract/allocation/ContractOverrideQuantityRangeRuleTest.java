package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractOverrideQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ContractOverrideQuantityRangeRule rule = new ContractOverrideQuantityRangeRule(32, 80);
        ContractOverride item = ContractOverrides.newContractOverride("x", "y");
        item.setQuantity(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
