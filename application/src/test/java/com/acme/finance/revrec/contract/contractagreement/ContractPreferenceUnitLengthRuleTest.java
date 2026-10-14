package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractPreferenceUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ContractPreferenceUnitLengthRule rule = new ContractPreferenceUnitLengthRule(32);
        ContractPreference item = ContractPreferences.newContractPreference("x", "y");
        item.setUnit("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
