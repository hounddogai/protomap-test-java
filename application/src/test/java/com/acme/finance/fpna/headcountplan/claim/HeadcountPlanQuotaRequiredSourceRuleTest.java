package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        HeadcountPlanQuotaRequiredSourceRule rule = new HeadcountPlanQuotaRequiredSourceRule("headcount plan quota needs an entry");
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
