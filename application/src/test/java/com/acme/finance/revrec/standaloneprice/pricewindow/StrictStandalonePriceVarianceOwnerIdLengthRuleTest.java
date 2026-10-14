package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStandalonePriceVarianceOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        StrictStandalonePriceVarianceOwnerIdLengthRule rule = new StrictStandalonePriceVarianceOwnerIdLengthRule(32);
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("x", "y");
        item.setOwnerId("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
