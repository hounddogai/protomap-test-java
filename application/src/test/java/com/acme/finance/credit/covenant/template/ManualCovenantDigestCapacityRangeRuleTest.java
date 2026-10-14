package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCovenantDigestCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ManualCovenantDigestCapacityRangeRule rule = new ManualCovenantDigestCapacityRangeRule(16, 16);
        ManualCovenantDigest item = ManualCovenantDigests.newManualCovenantDigest("x", "y");
        item.setCapacity(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
