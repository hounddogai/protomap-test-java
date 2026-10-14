package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        LenientVarianceAssignmentContactEmailLengthRule rule = new LenientVarianceAssignmentContactEmailLengthRule(16);
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
