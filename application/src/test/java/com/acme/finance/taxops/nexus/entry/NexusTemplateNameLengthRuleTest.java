package com.acme.finance.taxops.nexus.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusTemplateNameLengthRuleTest {
    @Test
    void flagsALongName() {
        NexusTemplateNameLengthRule rule = new NexusTemplateNameLengthRule(64);
        NexusTemplate item = NexusTemplates.newNexusTemplate("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
