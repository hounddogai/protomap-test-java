package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanLedgerMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RegionalHeadcountPlanLedgerMinimumRangeRule rule = new RegionalHeadcountPlanLedgerMinimumRangeRule(2.8, 3579.5);
        RegionalHeadcountPlanLedger item = RegionalHeadcountPlanLedgers.newRegionalHeadcountPlanLedger("x", "y");
        item.setMinimum(3581.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
