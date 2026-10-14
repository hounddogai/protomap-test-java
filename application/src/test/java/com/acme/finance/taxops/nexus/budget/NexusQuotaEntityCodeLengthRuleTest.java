package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusQuotaEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        NexusQuotaEntityCodeLengthRule rule = new NexusQuotaEntityCodeLengthRule(64);
        NexusQuota item = NexusQuotas.newNexusQuota("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
