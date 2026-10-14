package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryCashPositionManifestRequiredNameRule rule = new PrimaryCashPositionManifestRequiredNameRule("primary cash position manifest needs this field");
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
