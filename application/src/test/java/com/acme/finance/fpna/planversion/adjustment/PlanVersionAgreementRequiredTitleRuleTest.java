package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAgreementRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PlanVersionAgreementRequiredTitleRule rule = new PlanVersionAgreementRequiredTitleRule("plan version agreement needs this field");
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
