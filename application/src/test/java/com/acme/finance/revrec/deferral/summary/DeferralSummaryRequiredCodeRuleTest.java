package com.acme.finance.revrec.deferral.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralSummaryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralSummaryRequiredCodeRule rule = new DeferralSummaryRequiredCodeRule("deferral summary needs an entry");
        DeferralSummary item = DeferralSummaries.newDeferralSummary("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
