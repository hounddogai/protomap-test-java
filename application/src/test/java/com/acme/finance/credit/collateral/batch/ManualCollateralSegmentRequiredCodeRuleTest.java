package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCollateralSegmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualCollateralSegmentRequiredCodeRule rule = new ManualCollateralSegmentRequiredCodeRule("manual collateral segment needs this field");
        ManualCollateralSegment item = ManualCollateralSegments.newManualCollateralSegment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
