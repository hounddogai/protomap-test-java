package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractTierWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ContractTierWeightRangeRule rule = new ContractTierWeightRangeRule(9.9, 3510.1);
        ContractTier item = ContractTiers.newContractTier("x", "y");
        item.setWeight(3511.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
