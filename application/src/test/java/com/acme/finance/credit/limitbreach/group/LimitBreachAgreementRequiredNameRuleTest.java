package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachAgreementRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LimitBreachAgreementRequiredNameRule rule = new LimitBreachAgreementRequiredNameRule("limit breach agreement needs an entry");
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
