package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotAuditCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        TaxLotAuditCreatedAtRangeRule rule = new TaxLotAuditCreatedAtRangeRule(3600, 3600);
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
