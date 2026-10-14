package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleProposalTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScheduleProposalTaxRateRangeRule rule = new ScheduleProposalTaxRateRangeRule(5.0, 1350.4);
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("x", "y");
        item.setTaxRate(1351.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
