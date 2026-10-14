package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitManifestCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        SpendLimitManifestCeilingRangeRule rule = new SpendLimitManifestCeilingRangeRule(5.6, 589.1);
        SpendLimitManifest item = SpendLimitManifests.newSpendLimitManifest("x", "y");
        item.setCeiling(590.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
