package com.acme.finance.regreport.filing.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FilingManifestRequiredNameRule rule = new FilingManifestRequiredNameRule("filing manifest needs an entry");
        FilingManifest item = FilingManifests.newFilingManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
