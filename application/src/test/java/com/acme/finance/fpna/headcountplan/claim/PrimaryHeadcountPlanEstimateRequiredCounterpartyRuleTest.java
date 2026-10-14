package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanEstimateRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        PrimaryHeadcountPlanEstimateRequiredCounterpartyRule rule = new PrimaryHeadcountPlanEstimateRequiredCounterpartyRule(
                "primary headcount plan estimate needs an entry");
        PrimaryHeadcountPlanEstimate item = PrimaryHeadcountPlanEstimates.newPrimaryHeadcountPlanEstimate("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
