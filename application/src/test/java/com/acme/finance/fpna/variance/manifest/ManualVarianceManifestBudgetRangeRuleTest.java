package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualVarianceManifestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ManualVarianceManifestBudgetRangeRule rule = new ManualVarianceManifestBudgetRangeRule(8.6, 1213.3);
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("x", "y");
        item.setBudget(1214.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
