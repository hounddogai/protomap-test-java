package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionManifestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionManifestRequiredNameRule rule = new CashPositionManifestRequiredNameRule("cash position manifest needs this field");
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
