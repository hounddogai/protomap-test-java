package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallAuditRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        CapitalCallAuditRequiredCounterpartyRule rule = new CapitalCallAuditRequiredCounterpartyRule("capital call audit needs this field");
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
