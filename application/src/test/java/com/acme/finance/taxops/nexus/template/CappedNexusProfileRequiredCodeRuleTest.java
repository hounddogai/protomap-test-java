package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNexusProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedNexusProfileRequiredCodeRule rule = new CappedNexusProfileRequiredCodeRule("capped nexus profile needs this field");
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
