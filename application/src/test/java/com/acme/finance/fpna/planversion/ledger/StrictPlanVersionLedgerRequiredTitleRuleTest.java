package com.acme.finance.fpna.planversion.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPlanVersionLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictPlanVersionLedgerRequiredTitleRule rule = new StrictPlanVersionLedgerRequiredTitleRule("strict plan version ledger needs this field");
        StrictPlanVersionLedger item = StrictPlanVersionLedgers.newStrictPlanVersionLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
