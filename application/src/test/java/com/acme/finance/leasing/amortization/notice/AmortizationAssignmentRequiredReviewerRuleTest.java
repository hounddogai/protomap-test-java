package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationAssignmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        AmortizationAssignmentRequiredReviewerRule rule = new AmortizationAssignmentRequiredReviewerRule("amortization assignment needs an entry");
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
