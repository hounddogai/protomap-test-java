package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCovenantRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackCovenantRecordRequiredCodeRule rule = new FallbackCovenantRecordRequiredCodeRule("fallback covenant record needs a value");
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
