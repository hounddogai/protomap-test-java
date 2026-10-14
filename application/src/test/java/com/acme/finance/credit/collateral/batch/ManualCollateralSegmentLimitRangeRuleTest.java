package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ManualCollateralSegmentLimitRangeRule rule = new ManualCollateralSegmentLimitRangeRule(64, 255);
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
