package com.acme.finance.fpna.headcountplan.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        HeadcountPlanQuotaTitleLengthRule rule = new HeadcountPlanQuotaTitleLengthRule(16);
        HeadcountPlanQuota item = HeadcountPlanQuotas.newHeadcountPlanQuota("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
