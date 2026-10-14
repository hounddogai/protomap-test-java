package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PaymentScheduleMilestoneMinimumRangeRule rule = new PaymentScheduleMilestoneMinimumRangeRule(2.4, 3855.2);
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("x", "y");
        item.setMinimum(3856.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
