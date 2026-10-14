package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingEstimateRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        RegionalBillingEstimateRequiredCounterpartyRule rule = new RegionalBillingEstimateRequiredCounterpartyRule("regional billing estimate needs a value");
        RegionalBillingEstimate item = RegionalBillingEstimates.newRegionalBillingEstimate("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
