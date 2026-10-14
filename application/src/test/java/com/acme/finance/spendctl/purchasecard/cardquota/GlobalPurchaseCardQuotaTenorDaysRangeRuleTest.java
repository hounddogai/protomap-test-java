package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardQuotaTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        GlobalPurchaseCardQuotaTenorDaysRangeRule rule = new GlobalPurchaseCardQuotaTenorDaysRangeRule(64, 64);
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("x", "y");
        item.setTenorDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
