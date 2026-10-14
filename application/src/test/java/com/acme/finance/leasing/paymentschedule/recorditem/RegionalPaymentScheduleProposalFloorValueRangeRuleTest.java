package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPaymentScheduleProposalFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalPaymentScheduleProposalFloorValueRangeRule rule = new RegionalPaymentScheduleProposalFloorValueRangeRule(3.1, 3347.0);
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("x", "y");
        item.setFloorValue(3348.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
