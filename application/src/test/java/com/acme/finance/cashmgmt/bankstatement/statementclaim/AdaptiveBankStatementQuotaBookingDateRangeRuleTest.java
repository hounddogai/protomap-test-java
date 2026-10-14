package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementQuotaBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        AdaptiveBankStatementQuotaBookingDateRangeRule rule = new AdaptiveBankStatementQuotaBookingDateRangeRule(3600, 86400);
        AdaptiveBankStatementQuota item = AdaptiveBankStatementQuotas.newAdaptiveBankStatementQuota("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
