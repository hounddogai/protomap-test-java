package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxLotAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LenientTaxLotAuditRequiredTitleRule rule = new LenientTaxLotAuditRequiredTitleRule("lenient tax lot audit needs this field");
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
