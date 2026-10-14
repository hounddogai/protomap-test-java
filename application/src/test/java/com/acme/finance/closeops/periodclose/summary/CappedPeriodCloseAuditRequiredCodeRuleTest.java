package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CappedPeriodCloseAuditRequiredCodeRule rule = new CappedPeriodCloseAuditRequiredCodeRule("capped period close audit needs an entry");
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
