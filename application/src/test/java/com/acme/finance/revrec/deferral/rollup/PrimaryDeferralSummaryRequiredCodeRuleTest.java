package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryDeferralSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PrimaryDeferralSummaryRequiredCodeRule rule = new PrimaryDeferralSummaryRequiredCodeRule("primary deferral summary needs an entry");
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
