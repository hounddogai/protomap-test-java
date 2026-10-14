package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CollateralSegmentCodeLengthRule rule = new CollateralSegmentCodeLengthRule(255);
        CollateralSegment item = CollateralSegments.newCollateralSegment("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
