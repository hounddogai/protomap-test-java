package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverExceptionSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        GlobalDriverExceptionSummaryLengthRule rule = new GlobalDriverExceptionSummaryLengthRule(80);
        GlobalDriverException item = GlobalDriverExceptions.newGlobalDriverException("x", "y");
        item.setSummary("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
