package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackContractExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackContractExceptionRequiredCodeRule rule = new FallbackContractExceptionRequiredCodeRule("fallback contract exception needs an entry");
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
