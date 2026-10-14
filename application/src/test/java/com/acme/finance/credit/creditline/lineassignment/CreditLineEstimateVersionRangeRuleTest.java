package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineEstimateVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        CreditLineEstimateVersionRangeRule rule = new CreditLineEstimateVersionRangeRule(32, 32);
        CreditLineEstimate item = CreditLineEstimates.newCreditLineEstimate("x", "y");
        item.setVersion(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
