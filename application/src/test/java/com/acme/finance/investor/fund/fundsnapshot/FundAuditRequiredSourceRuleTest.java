package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAuditRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        FundAuditRequiredSourceRule rule = new FundAuditRequiredSourceRule("fund audit needs this field");
        FundAudit item = FundAudits.newFundAudit("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
