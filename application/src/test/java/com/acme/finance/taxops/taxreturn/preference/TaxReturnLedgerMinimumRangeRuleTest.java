package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnLedgerMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        TaxReturnLedgerMinimumRangeRule rule = new TaxReturnLedgerMinimumRangeRule(3.3, 1551.2);
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("x", "y");
        item.setMinimum(1552.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
