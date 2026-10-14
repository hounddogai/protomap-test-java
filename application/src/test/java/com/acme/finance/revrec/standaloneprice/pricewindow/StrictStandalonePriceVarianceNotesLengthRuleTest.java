package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStandalonePriceVarianceNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        StrictStandalonePriceVarianceNotesLengthRule rule = new StrictStandalonePriceVarianceNotesLengthRule(64);
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
