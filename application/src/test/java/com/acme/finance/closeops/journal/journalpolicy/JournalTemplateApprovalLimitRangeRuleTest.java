package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalTemplateApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        JournalTemplateApprovalLimitRangeRule rule = new JournalTemplateApprovalLimitRangeRule(0.8, 2321.4);
        JournalTemplate item = JournalTemplates.newJournalTemplate("x", "y");
        item.setApprovalLimit(2322.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
