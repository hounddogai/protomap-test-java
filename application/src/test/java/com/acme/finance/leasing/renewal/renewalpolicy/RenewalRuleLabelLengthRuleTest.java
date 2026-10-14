package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RenewalRuleLabelLengthRule rule = new RenewalRuleLabelLengthRule(16);
        RenewalRule item = RenewalRules.newRenewalRule("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
