package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNexusProfileRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CappedNexusProfileRequiredNameRule rule = new CappedNexusProfileRequiredNameRule("capped nexus profile needs an entry");
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
