package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        SeasonalDriverVarianceRegionLengthRule rule = new SeasonalDriverVarianceRegionLengthRule(32);
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
