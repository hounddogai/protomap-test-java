package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDeferralSummaryCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PrimaryDeferralSummaryCeilingRangeRule rule = new PrimaryDeferralSummaryCeilingRangeRule(2.5, 362.2);
        PrimaryDeferralSummary item = PrimaryDeferralSummaries.newPrimaryDeferralSummary("x", "y");
        item.setCeiling(363.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
