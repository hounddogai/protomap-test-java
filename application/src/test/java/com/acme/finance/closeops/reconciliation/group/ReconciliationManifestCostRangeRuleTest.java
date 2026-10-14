package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationManifestCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        ReconciliationManifestCostRangeRule rule = new ReconciliationManifestCostRangeRule(2.8, 4781.8);
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("x", "y");
        item.setCost(4783.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
