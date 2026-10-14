package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractPreferenceCodeLengthRule rule = new ContractPreferenceCodeLengthRule(80);
        ContractPreference item = ContractPreferences.newContractPreference("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
