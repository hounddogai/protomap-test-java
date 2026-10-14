package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        GlobalStandalonePriceVarianceRequiredSegmentRule rule = new GlobalStandalonePriceVarianceRequiredSegmentRule("global standalone price variance needs a value");
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
