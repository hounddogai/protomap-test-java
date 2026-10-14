package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionSlotInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        PlanVersionSlotInvoiceRefLengthRule rule = new PlanVersionSlotInvoiceRefLengthRule(86400);
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("x", "y");
        item.setInvoiceRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
