package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        RegionalHeadcountPlanLedgerRequiredRegionRule rule = new RegionalHeadcountPlanLedgerRequiredRegionRule("regional headcount plan ledger needs an entry");
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
