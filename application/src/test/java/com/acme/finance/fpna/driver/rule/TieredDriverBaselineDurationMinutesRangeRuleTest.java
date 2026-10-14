package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDriverBaselineDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        TieredDriverBaselineDurationMinutesRangeRule rule = new TieredDriverBaselineDurationMinutesRangeRule(16, 255);
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
