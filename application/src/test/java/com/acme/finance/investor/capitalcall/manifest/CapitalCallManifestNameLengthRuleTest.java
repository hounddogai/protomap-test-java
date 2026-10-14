package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallManifestNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CapitalCallManifestNameLengthRule rule = new CapitalCallManifestNameLengthRule(255);
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
