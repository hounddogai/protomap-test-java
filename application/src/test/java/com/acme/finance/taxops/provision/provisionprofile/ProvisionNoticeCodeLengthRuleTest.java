package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionNoticeCodeLengthRule rule = new ProvisionNoticeCodeLengthRule(86400);
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
