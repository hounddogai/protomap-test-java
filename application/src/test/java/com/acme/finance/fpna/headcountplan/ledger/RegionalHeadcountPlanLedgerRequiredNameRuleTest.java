package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalHeadcountPlanLedgerRequiredNameRule rule = new RegionalHeadcountPlanLedgerRequiredNameRule("regional headcount plan ledger needs this field");
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
