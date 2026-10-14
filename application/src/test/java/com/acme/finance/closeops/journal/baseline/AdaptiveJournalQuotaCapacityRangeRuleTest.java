package com.acme.finance.closeops.journal.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveJournalQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        AdaptiveJournalQuotaCapacityRangeRule rule = new AdaptiveJournalQuotaCapacityRangeRule(32, 120);
        AdaptiveJournalQuota item = AdaptiveJournalQuotas.newAdaptiveJournalQuota("x", "y");
        item.setCapacity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
