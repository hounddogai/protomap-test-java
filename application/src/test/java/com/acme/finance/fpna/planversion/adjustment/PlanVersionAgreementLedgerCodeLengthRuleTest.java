package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAgreementLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        PlanVersionAgreementLedgerCodeLengthRule rule = new PlanVersionAgreementLedgerCodeLengthRule(16);
        PlanVersionAgreement item = PlanVersionAgreements.newPlanVersionAgreement("x", "y");
        item.setLedgerCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
