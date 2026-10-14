package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBankStatementQuotaCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        RegionalBankStatementQuotaCapacityRangeRule rule = new RegionalBankStatementQuotaCapacityRangeRule(64, 255);
        RegionalBankStatementQuota item = RegionalBankStatementQuotas.newRegionalBankStatementQuota("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
