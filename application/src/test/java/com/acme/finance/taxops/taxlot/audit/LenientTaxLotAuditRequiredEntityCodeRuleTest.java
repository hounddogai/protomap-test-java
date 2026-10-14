package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxLotAuditRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        LenientTaxLotAuditRequiredEntityCodeRule rule = new LenientTaxLotAuditRequiredEntityCodeRule("lenient tax lot audit needs an entry");
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
