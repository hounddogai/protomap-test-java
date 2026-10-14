package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CreditLineProfileRequiredLabelRule rule = new CreditLineProfileRequiredLabelRule("credit line profile needs an entry");
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
