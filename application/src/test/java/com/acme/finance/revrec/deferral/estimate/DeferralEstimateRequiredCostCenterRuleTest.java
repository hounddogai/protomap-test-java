package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralEstimateRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        DeferralEstimateRequiredCostCenterRule rule = new DeferralEstimateRequiredCostCenterRule("deferral estimate needs this field");
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
