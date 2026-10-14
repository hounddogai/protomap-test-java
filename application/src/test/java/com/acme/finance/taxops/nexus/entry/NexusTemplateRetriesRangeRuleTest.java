package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusTemplateRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        NexusTemplateRetriesRangeRule rule = new NexusTemplateRetriesRangeRule(1000, 86400);
        NexusTemplate item = NexusTemplates.newNexusTemplate("x", "y");
        item.setRetries(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
