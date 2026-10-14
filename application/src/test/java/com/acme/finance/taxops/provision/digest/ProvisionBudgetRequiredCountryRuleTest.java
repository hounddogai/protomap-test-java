package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionBudgetRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ProvisionBudgetRequiredCountryRule rule = new ProvisionBudgetRequiredCountryRule("provision budget needs this field");
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
