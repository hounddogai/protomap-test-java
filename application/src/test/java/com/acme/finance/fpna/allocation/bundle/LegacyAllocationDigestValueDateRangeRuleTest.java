package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAllocationDigestValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        LegacyAllocationDigestValueDateRangeRule rule = new LegacyAllocationDigestValueDateRangeRule(64, 86400);
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
