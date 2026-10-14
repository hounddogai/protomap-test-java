package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveJournalQuotaRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        AdaptiveJournalQuotaRequiredLabelRule rule = new AdaptiveJournalQuotaRequiredLabelRule("adaptive journal quota needs this field");
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
