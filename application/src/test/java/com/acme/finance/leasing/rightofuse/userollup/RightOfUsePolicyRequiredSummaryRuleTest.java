package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUsePolicyRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RightOfUsePolicyRequiredSummaryRule rule = new RightOfUsePolicyRequiredSummaryRule("right of use policy needs this field");
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
