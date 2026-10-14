package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallManifestRequiredCodeRule rule = new CapitalCallManifestRequiredCodeRule("capital call manifest needs an entry");
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
