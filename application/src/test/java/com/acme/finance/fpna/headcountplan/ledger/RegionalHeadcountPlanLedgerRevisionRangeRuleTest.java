package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        RegionalHeadcountPlanLedgerRevisionRangeRule rule = new RegionalHeadcountPlanLedgerRevisionRangeRule(64, 120);
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
