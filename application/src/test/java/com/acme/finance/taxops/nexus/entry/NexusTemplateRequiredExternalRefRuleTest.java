package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusTemplateRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        NexusTemplateRequiredExternalRefRule rule = new NexusTemplateRequiredExternalRefRule("nexus template needs an entry");
        NexusTemplate item = NexusTemplates.newNexusTemplate("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
