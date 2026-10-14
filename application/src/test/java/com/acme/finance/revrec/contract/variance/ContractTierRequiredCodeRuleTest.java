package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractTierRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractTierRequiredCodeRule rule = new ContractTierRequiredCodeRule("contract tier needs a value");
        ContractTier item = ContractTiers.newContractTier("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
