package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalPaymentScheduleProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalPaymentScheduleProposalCodeLengthRule rule = new RegionalPaymentScheduleProposalCodeLengthRule(64);
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
