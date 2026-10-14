package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralSegmentDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        CollateralSegmentDurationMinutesRangeRule rule = new CollateralSegmentDurationMinutesRangeRule(32, 80);
        CollateralSegment item = CollateralSegments.newCollateralSegment("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
