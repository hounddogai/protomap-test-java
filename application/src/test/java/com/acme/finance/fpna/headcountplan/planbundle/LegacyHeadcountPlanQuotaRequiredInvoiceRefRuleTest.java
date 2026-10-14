package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanQuotaRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        LegacyHeadcountPlanQuotaRequiredInvoiceRefRule rule = new LegacyHeadcountPlanQuotaRequiredInvoiceRefRule("legacy headcount plan quota needs a value");
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
