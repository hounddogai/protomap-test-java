package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WithholdingAuditRequiredCodeRule rule = new WithholdingAuditRequiredCodeRule("withholding audit needs an entry");
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
