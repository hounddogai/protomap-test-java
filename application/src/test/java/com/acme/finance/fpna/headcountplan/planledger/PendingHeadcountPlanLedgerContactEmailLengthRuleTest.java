package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingHeadcountPlanLedgerContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        PendingHeadcountPlanLedgerContactEmailLengthRule rule = new PendingHeadcountPlanLedgerContactEmailLengthRule(16);
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("x", "y");
        item.setContactEmail("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
