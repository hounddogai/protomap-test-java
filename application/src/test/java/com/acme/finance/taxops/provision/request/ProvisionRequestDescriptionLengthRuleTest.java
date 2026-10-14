package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionRequestDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ProvisionRequestDescriptionLengthRule rule = new ProvisionRequestDescriptionLengthRule(120);
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("x", "y");
        item.setDescription("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
