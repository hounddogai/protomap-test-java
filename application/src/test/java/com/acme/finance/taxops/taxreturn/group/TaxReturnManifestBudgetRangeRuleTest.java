package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnManifestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        TaxReturnManifestBudgetRangeRule rule = new TaxReturnManifestBudgetRangeRule(9.8, 1684.9);
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("x", "y");
        item.setBudget(1686.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
