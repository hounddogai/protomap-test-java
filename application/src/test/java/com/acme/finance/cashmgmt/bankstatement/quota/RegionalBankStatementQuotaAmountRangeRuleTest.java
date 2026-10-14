package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        RegionalBankStatementQuotaAmountRangeRule rule = new RegionalBankStatementQuotaAmountRangeRule(4.6, 4475.4);
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("x", "y");
        item.setAmount(4476.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
