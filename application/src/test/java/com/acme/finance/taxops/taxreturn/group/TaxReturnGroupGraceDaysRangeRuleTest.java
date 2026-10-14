package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnGroupGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        TaxReturnGroupGraceDaysRangeRule rule = new TaxReturnGroupGraceDaysRangeRule(32, 32);
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("x", "y");
        item.setGraceDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
