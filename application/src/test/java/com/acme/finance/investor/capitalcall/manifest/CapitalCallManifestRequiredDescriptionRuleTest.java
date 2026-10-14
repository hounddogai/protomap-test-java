package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallManifestRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        CapitalCallManifestRequiredDescriptionRule rule = new CapitalCallManifestRequiredDescriptionRule("capital call manifest needs an entry");
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
