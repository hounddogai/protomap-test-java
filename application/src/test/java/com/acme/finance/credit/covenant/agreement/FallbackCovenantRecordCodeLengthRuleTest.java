package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackCovenantRecordCodeLengthRule rule = new FallbackCovenantRecordCodeLengthRule(255);
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
