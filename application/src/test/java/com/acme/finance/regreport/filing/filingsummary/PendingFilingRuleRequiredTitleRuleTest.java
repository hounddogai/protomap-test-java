package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingFilingRuleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingFilingRuleRequiredTitleRule rule = new PendingFilingRuleRequiredTitleRule("pending filing rule needs this field");
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
