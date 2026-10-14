package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryCashPositionManifestRequiredCodeRule rule = new PrimaryCashPositionManifestRequiredCodeRule("primary cash position manifest needs an entry");
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
