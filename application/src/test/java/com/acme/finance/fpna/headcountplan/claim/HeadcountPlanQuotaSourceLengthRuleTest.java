package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        HeadcountPlanQuotaSourceLengthRule rule = new HeadcountPlanQuotaSourceLengthRule(255);
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("x", "y");
        item.setSource("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
