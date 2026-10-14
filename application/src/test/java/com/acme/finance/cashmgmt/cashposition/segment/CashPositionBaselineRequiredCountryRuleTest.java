package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionBaselineRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        CashPositionBaselineRequiredCountryRule rule = new CashPositionBaselineRequiredCountryRule("cash position baseline needs this field");
        CashPositionBaseline item = CashPositionBaselines.newCashPositionBaseline("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
