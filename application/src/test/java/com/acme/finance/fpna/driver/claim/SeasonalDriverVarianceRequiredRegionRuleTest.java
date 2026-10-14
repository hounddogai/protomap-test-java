package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalDriverVarianceRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        SeasonalDriverVarianceRequiredRegionRule rule = new SeasonalDriverVarianceRequiredRegionRule("seasonal driver variance needs a value");
        SeasonalDriverVariance item = SeasonalDriverVariances.newSeasonalDriverVariance("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
