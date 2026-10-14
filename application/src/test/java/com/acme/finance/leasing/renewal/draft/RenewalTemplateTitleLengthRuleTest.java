package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalTemplateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RenewalTemplateTitleLengthRule rule = new RenewalTemplateTitleLengthRule(3600);
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
