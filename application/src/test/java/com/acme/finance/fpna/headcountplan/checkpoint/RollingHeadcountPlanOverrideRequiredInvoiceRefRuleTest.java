package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingHeadcountPlanOverrideRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        RollingHeadcountPlanOverrideRequiredInvoiceRefRule rule = new RollingHeadcountPlanOverrideRequiredInvoiceRefRule("rolling headcount plan override needs a value");
        RollingHeadcountPlanOverride item = RollingHeadcountPlanOverrides.newRollingHeadcountPlanOverride("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
