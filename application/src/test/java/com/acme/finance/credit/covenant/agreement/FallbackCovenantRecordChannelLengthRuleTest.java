package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        FallbackCovenantRecordChannelLengthRule rule = new FallbackCovenantRecordChannelLengthRule(64);
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
