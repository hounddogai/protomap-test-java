package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingFilingRuleRequiredCodeRule rule = new PendingFilingRuleRequiredCodeRule("pending filing rule needs a value");
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
