package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveJournalQuotaRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        AdaptiveJournalQuotaRatioRangeRule rule = new AdaptiveJournalQuotaRatioRangeRule(5.9, 4350.8);
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("x", "y");
        item.setRatio(4352.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
