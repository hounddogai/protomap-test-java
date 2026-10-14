package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        RollingHeadcountPlanOverrideInvoiceRefLengthRule rule = new RollingHeadcountPlanOverrideInvoiceRefLengthRule(16);
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("x", "y");
        item.setInvoiceRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
