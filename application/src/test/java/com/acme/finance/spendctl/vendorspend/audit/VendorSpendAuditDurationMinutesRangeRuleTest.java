package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendAuditDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        VendorSpendAuditDurationMinutesRangeRule rule = new VendorSpendAuditDurationMinutesRangeRule(64, 120);
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
