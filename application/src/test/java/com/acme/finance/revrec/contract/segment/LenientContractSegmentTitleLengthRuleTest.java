package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientContractSegmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientContractSegmentTitleLengthRule rule = new LenientContractSegmentTitleLengthRule(1000);
        LenientContractSegment item = LenientContractSegments.newLenientContractSegment("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
