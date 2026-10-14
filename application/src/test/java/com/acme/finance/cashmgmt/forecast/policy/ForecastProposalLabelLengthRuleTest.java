package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ForecastProposalLabelLengthRule rule = new ForecastProposalLabelLengthRule(120);
        ForecastProposal item = ForecastProposals.newForecastProposal("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
