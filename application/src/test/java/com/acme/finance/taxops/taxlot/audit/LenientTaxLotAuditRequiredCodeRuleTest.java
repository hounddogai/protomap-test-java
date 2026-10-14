package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxLotAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientTaxLotAuditRequiredCodeRule rule = new LenientTaxLotAuditRequiredCodeRule("lenient tax lot audit needs an entry");
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
