package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxLotAuditCodeLengthRule rule = new TaxLotAuditCodeLengthRule(80);
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
