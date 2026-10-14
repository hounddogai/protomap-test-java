package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalLimitBreachAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalLimitBreachAgreementRequiredTitleRule rule = new RegionalLimitBreachAgreementRequiredTitleRule("regional limit breach agreement needs an entry");
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
