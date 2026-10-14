package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScheduleQuotaRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedScheduleQuotaRequiredTitleRule rule = new CappedScheduleQuotaRequiredTitleRule("capped schedule quota needs an entry");
        CappedScheduleQuota item = CappedScheduleQuotas.newCappedScheduleQuota("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
