package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRuleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RenewalRuleNameLengthRule rule = new RenewalRuleNameLengthRule(32);
        RenewalRule item = RenewalRules.newRenewalRule("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
