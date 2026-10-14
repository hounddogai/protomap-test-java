package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusTemplateExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        NexusTemplateExternalRefLengthRule rule = new NexusTemplateExternalRefLengthRule(16);
        NexusTemplate item = NexusTemplates.newNexusTemplate("x", "y");
        item.setExternalRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
