package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSegmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        CollateralSegmentContactEmailLengthRule rule = new CollateralSegmentContactEmailLengthRule(64);
        CollateralSegment item = CollateralSegments.newCollateralSegment("x", "y");
        item.setContactEmail("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
