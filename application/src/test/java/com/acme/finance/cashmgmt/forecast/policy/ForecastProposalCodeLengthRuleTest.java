package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ForecastProposalCodeLengthRule rule = new ForecastProposalCodeLengthRule(1000);
        ForecastProposal item = ForecastProposals.newForecastProposal("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
