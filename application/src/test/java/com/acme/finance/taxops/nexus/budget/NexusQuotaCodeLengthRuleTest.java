package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NexusQuotaCodeLengthRule rule = new NexusQuotaCodeLengthRule(1000);
        NexusQuota item = NexusQuotas.newNexusQuota("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
