package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendAuditOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        VendorSpendAuditOwnerIdLengthRule rule = new VendorSpendAuditOwnerIdLengthRule(1000);
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("x", "y");
        item.setOwnerId("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
