package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VendorSpendAuditCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        VendorSpendAuditCostCenterLengthRule rule = new VendorSpendAuditCostCenterLengthRule(120);
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("x", "y");
        item.setCostCenter("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
