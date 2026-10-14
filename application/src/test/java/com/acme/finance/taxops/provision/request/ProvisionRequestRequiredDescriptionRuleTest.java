package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionRequestRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ProvisionRequestRequiredDescriptionRule rule = new ProvisionRequestRequiredDescriptionRule("provision request needs this field");
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
