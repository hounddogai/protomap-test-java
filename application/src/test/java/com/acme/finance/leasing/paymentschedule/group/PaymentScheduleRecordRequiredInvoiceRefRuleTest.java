package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PaymentScheduleRecordRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        PaymentScheduleRecordRequiredInvoiceRefRule rule = new PaymentScheduleRecordRequiredInvoiceRefRule("payment schedule record needs this field");
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
