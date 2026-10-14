package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionManifestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CashPositionManifestRequiredTitleRule rule = new CashPositionManifestRequiredTitleRule("cash position manifest needs a value");
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
