package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractTierValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ContractTierValueDateRangeRule rule = new ContractTierValueDateRangeRule(80, 3600);
        ContractTier item = ContractTiers.newContractTier("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
