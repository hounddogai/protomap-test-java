package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachQuotaRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        LimitBreachQuotaRequiredSegmentRule rule = new LimitBreachQuotaRequiredSegmentRule("limit breach quota needs a value");
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
