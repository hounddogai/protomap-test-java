package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientContractSegmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LenientContractSegmentWeightRangeRule rule = new LenientContractSegmentWeightRangeRule(9.4, 2437.3);
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("x", "y");
        item.setWeight(2438.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
