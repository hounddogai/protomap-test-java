package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StandalonePriceOverrideCategoryLengthRule rule = new StandalonePriceOverrideCategoryLengthRule(80);
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("x", "y");
        item.setCategory("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
