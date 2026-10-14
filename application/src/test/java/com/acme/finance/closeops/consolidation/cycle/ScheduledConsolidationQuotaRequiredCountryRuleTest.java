package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationQuotaRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        ScheduledConsolidationQuotaRequiredCountryRule rule = new ScheduledConsolidationQuotaRequiredCountryRule("scheduled consolidation quota needs this field");
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
