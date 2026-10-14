package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ProvisionRequestCodeLengthRule rule = new ProvisionRequestCodeLengthRule(86400);
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
