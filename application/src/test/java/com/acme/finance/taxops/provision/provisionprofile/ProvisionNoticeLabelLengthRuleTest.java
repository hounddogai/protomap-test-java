package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionNoticeLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ProvisionNoticeLabelLengthRule rule = new ProvisionNoticeLabelLengthRule(255);
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
