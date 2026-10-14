package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractOverrideRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractOverrideRequiredCodeRule rule = new ContractOverrideRequiredCodeRule("contract override needs this field");
        ContractOverride item = ContractOverrides.newContractOverride("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
