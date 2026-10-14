package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationQuotaRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledConsolidationQuotaRequiredCodeRule rule = new ScheduledConsolidationQuotaRequiredCodeRule("scheduled consolidation quota needs a value");
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
