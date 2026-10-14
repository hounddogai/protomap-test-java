package com.acme.finance.closeops.consolidation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationQuotaCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledConsolidationQuotaCodeLengthRule rule = new ScheduledConsolidationQuotaCodeLengthRule(1000);
        ScheduledConsolidationQuota item = ScheduledConsolidationQuotas.newScheduledConsolidationQuota("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
