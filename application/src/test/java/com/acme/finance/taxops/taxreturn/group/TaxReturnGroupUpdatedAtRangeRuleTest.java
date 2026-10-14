package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnGroupUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        TaxReturnGroupUpdatedAtRangeRule rule = new TaxReturnGroupUpdatedAtRangeRule(1000, 3600);
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
