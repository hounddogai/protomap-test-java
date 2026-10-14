package com.acme.finance.cashmgmt.forecast.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedForecastAgreementRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        BatchedForecastAgreementRequiredInvoiceRefRule rule = new BatchedForecastAgreementRequiredInvoiceRefRule("batched forecast agreement needs a value");
        BatchedForecastAgreement item = BatchedForecastAgreements.newBatchedForecastAgreement("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
