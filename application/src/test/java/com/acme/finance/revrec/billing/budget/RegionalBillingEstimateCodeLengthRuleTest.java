package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingEstimateCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalBillingEstimateCodeLengthRule rule = new RegionalBillingEstimateCodeLengthRule(16);
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
