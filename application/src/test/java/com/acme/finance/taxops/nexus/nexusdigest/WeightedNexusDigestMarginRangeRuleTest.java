package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedNexusDigestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        WeightedNexusDigestMarginRangeRule rule = new WeightedNexusDigestMarginRangeRule(1.5, 2169.9);
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("x", "y");
        item.setMargin(2171.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
