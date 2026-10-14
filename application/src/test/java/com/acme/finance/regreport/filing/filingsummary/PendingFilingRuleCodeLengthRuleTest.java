package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PendingFilingRuleCodeLengthRule rule = new PendingFilingRuleCodeLengthRule(120);
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
