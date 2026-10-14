package com.acme.finance.taxops.nexus.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedNexusProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedNexusProfileCodeLengthRule rule = new CappedNexusProfileCodeLengthRule(120);
        CappedNexusProfile item = CappedNexusProfiles.newCappedNexusProfile("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
