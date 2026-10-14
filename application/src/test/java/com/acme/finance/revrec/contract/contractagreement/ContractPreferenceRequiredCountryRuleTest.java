package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractPreferenceRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ContractPreferenceRequiredCountryRule rule = new ContractPreferenceRequiredCountryRule("contract preference needs an entry");
        ContractPreference item = ContractPreferences.newContractPreference("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
