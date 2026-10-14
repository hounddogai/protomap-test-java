package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAllocationDigestRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        LegacyAllocationDigestRequiredPhoneRule rule = new LegacyAllocationDigestRequiredPhoneRule("legacy allocation digest needs this field");
        LegacyAllocationDigest item = LegacyAllocationDigests.newLegacyAllocationDigest("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
