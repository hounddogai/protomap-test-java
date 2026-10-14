package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualCollateralSegmentTitleLengthRule rule = new ManualCollateralSegmentTitleLengthRule(86400);
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
