package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDriverDigestDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        FallbackDriverDigestDurationMinutesRangeRule rule = new FallbackDriverDigestDurationMinutesRangeRule(80, 120);
        FallbackDriverDigest item = FallbackDriverDigests.newFallbackDriverDigest("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
