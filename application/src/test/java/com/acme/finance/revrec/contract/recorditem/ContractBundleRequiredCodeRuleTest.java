package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractBundleRequiredCodeRule rule = new ContractBundleRequiredCodeRule("contract bundle needs a value");
        ContractBundle item = ContractBundles.newContractBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
