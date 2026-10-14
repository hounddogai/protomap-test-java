package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyAllocationDigestCodeLengthRule rule = new LegacyAllocationDigestCodeLengthRule(86400);
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
