package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        AdaptiveBankStatementQuotaRequiredUnitRule rule = new AdaptiveBankStatementQuotaRequiredUnitRule("adaptive bank statement quota needs an entry");
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
