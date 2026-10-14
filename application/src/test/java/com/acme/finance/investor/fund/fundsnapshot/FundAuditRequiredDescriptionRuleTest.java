package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAuditRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        FundAuditRequiredDescriptionRule rule = new FundAuditRequiredDescriptionRule("fund audit needs a value");
        FundAudit item = FundAudits.newFundAudit("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
