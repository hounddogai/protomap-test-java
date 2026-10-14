package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAgreementWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        PlanVersionAgreementWeightRangeRule rule = new PlanVersionAgreementWeightRangeRule(8.3, 3575.5);
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("x", "y");
        item.setWeight(3577.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
