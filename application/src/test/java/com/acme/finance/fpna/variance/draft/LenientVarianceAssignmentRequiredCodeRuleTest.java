package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientVarianceAssignmentRequiredCodeRule rule = new LenientVarianceAssignmentRequiredCodeRule("lenient variance assignment needs this field");
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
