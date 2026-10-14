package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantManifestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        CovenantManifestBudgetRangeRule rule = new CovenantManifestBudgetRangeRule(0.4, 2337.2);
        CovenantManifest item = CovenantManifests.newCovenantManifest("x", "y");
        item.setBudget(2338.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
