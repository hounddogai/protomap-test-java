package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledPaymentScheduleProposalRequiredNameRule rule = new ScheduledPaymentScheduleProposalRequiredNameRule(
                "scheduled payment schedule proposal needs a value");
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
