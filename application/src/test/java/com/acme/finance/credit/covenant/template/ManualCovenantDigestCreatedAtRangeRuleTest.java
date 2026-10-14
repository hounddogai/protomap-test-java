package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCovenantDigestCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ManualCovenantDigestCreatedAtRangeRule rule = new ManualCovenantDigestCreatedAtRangeRule(32, 3600);
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
