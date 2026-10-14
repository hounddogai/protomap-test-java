package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        StatutoryReturnLedgerDiscountRangeRule rule = new StatutoryReturnLedgerDiscountRangeRule(4.7, 891.0);
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("x", "y");
        item.setDiscount(892.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
