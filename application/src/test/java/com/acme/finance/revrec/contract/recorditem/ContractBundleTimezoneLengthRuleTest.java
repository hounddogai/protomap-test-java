package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractBundleTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        ContractBundleTimezoneLengthRule rule = new ContractBundleTimezoneLengthRule(255);
        ContractBundle item = ContractBundles.newContractBundle("x", "y");
        item.setTimezone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
