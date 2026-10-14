package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTargetDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        StandalonePriceTargetDurationMinutesRangeRule rule = new StandalonePriceTargetDurationMinutesRangeRule(3600, 86400);
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
