package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledPaymentScheduleProposalRequiredCodeRule rule = new ScheduledPaymentScheduleProposalRequiredCodeRule(
                "scheduled payment schedule proposal needs this field");
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
