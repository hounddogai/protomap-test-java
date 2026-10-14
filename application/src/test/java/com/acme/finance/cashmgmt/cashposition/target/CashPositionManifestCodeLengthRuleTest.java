package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionManifestCodeLengthRule rule = new CashPositionManifestCodeLengthRule(86400);
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
