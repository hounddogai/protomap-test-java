package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceMilestoneChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LenientVarianceMilestoneChecksumLengthRule rule = new LenientVarianceMilestoneChecksumLengthRule(1000);
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("x", "y");
        item.setChecksum("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
