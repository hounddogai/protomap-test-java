package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackContractExceptionRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        FallbackContractExceptionRetriesRangeRule rule = new FallbackContractExceptionRetriesRangeRule(80, 120);
        FallbackContractException item = FallbackContractExceptions.newFallbackContractException("x", "y");
        item.setRetries(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
