package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceQuotaCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        StandalonePriceQuotaCategoryLengthRule rule = new StandalonePriceQuotaCategoryLengthRule(3600);
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("x", "y");
        item.setCategory("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
