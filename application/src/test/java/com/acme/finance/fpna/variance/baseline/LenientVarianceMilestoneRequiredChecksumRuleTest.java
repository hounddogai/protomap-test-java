package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceMilestoneRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        LenientVarianceMilestoneRequiredChecksumRule rule = new LenientVarianceMilestoneRequiredChecksumRule("lenient variance milestone needs an entry");
        LenientVarianceMilestone item = LenientVarianceMilestones.newLenientVarianceMilestone("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
