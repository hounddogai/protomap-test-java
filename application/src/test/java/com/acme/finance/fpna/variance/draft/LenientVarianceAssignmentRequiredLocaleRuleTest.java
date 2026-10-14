package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientVarianceAssignmentRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        LenientVarianceAssignmentRequiredLocaleRule rule = new LenientVarianceAssignmentRequiredLocaleRule("lenient variance assignment needs this field");
        LenientVarianceAssignment item = LenientVarianceAssignments.newLenientVarianceAssignment("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
