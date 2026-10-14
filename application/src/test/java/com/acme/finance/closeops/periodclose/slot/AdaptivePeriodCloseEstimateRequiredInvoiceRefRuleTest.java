package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseEstimateRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        AdaptivePeriodCloseEstimateRequiredInvoiceRefRule rule = new AdaptivePeriodCloseEstimateRequiredInvoiceRefRule("adaptive period close estimate needs this field");
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
