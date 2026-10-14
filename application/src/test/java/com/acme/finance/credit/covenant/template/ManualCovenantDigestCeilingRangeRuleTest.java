package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCovenantDigestCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ManualCovenantDigestCeilingRangeRule rule = new ManualCovenantDigestCeilingRangeRule(9.5, 3440.7);
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("x", "y");
        item.setCeiling(3442.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
