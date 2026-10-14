package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractBundleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ContractBundleRequiredNameRule rule = new ContractBundleRequiredNameRule("contract bundle needs an entry");
        ContractBundle item = ContractBundles.newContractBundle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
