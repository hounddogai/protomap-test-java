package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceQuotaDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        StandalonePriceQuotaDurationMinutesRangeRule rule = new StandalonePriceQuotaDurationMinutesRangeRule(32, 86400);
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
