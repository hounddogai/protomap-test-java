package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CashPositionManifestTitleLengthRule rule = new CashPositionManifestTitleLengthRule(64);
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
