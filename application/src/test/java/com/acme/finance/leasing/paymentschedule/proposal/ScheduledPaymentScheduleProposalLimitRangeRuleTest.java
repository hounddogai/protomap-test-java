package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduledPaymentScheduleProposalLimitRangeRule rule = new ScheduledPaymentScheduleProposalLimitRangeRule(86400, 86400);
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
