package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractSegmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        LenientContractSegmentValueDateRangeRule rule = new LenientContractSegmentValueDateRangeRule(16, 3600);
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("x", "y");
        item.setValueDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
