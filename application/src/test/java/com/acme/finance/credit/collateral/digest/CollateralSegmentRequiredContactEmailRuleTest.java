package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSegmentRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        CollateralSegmentRequiredContactEmailRule rule = new CollateralSegmentRequiredContactEmailRule("collateral segment needs this field");
        CollateralSegment item = CollateralSegments.newCollateralSegment("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
