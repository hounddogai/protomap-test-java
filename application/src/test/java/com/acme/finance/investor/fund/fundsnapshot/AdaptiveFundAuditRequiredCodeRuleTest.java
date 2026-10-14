package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFundAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveFundAuditRequiredCodeRule rule = new AdaptiveFundAuditRequiredCodeRule("adaptive fund audit needs a value");
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
