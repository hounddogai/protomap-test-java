package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusQuotaRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        NexusQuotaRequiredNameRule rule = new NexusQuotaRequiredNameRule("nexus quota needs an entry");
        NexusQuota item = NexusQuotas.newNexusQuota("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
