package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnOverrideBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        StrictTaxReturnOverrideBudgetRangeRule rule = new StrictTaxReturnOverrideBudgetRangeRule(6.1, 4564.1);
        StrictTaxReturnOverride item = StrictTaxReturnOverrides.newStrictTaxReturnOverride("x", "y");
        item.setBudget(4565.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
