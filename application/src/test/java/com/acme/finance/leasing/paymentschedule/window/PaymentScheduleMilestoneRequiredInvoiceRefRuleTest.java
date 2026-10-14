package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleMilestoneRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        PaymentScheduleMilestoneRequiredInvoiceRefRule rule = new PaymentScheduleMilestoneRequiredInvoiceRefRule("payment schedule milestone needs this field");
        PaymentScheduleMilestone item = PaymentScheduleMilestones.newPaymentScheduleMilestone("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
