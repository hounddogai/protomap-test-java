package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AdaptiveBankStatementQuotaRequiredNameRule rule = new AdaptiveBankStatementQuotaRequiredNameRule("adaptive bank statement quota needs this field");
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
