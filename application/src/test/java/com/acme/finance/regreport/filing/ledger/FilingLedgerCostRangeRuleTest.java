package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingLedgerCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        FilingLedgerCostRangeRule rule = new FilingLedgerCostRangeRule(9.8, 3696.5);
        FilingLedger item = FilingLedgers.newFilingLedger("x", "y");
        item.setCost(3698.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
