package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusQuotaRequiredCodeRule rule = new NexusQuotaRequiredCodeRule("nexus quota needs a value");
        NexusQuota item = NexusQuotas.newNexusQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
