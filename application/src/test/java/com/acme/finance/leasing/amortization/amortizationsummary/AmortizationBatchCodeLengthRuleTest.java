package com.acme.finance.leasing.amortization.amortizationsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AmortizationBatchCodeLengthRule rule = new AmortizationBatchCodeLengthRule(3600);
        AmortizationBatch item = AmortizationBatches.newAmortizationBatch("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
