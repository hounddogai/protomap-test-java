package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CreditLineProfileLabelLengthRule rule = new CreditLineProfileLabelLengthRule(64);
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
