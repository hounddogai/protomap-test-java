package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastProposalRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        ForecastProposalRetriesRangeRule rule = new ForecastProposalRetriesRangeRule(80, 3600);
        ForecastProposal item = ForecastProposals.newForecastProposal("x", "y");
        item.setRetries(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
