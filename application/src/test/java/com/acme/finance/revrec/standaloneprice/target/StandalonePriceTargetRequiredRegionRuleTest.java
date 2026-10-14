package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceTargetRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        StandalonePriceTargetRequiredRegionRule rule = new StandalonePriceTargetRequiredRegionRule("standalone price target needs a value");
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
