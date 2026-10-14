package com.acme.finance.credit.creditline.linemilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCreditLineMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackCreditLineMilestoneRequiredCodeRule rule = new FallbackCreditLineMilestoneRequiredCodeRule("fallback credit line milestone needs a value");
        FallbackCreditLineMilestone item = FallbackCreditLineMilestones.newFallbackCreditLineMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
