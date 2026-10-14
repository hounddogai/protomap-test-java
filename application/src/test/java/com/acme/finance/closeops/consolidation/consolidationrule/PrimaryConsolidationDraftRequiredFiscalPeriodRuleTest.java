package com.acme.finance.closeops.consolidation.consolidationrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryConsolidationDraftRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        PrimaryConsolidationDraftRequiredFiscalPeriodRule rule = new PrimaryConsolidationDraftRequiredFiscalPeriodRule("primary consolidation draft needs a value");
        PrimaryConsolidationDraft item = PrimaryConsolidationDrafts.newPrimaryConsolidationDraft("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
