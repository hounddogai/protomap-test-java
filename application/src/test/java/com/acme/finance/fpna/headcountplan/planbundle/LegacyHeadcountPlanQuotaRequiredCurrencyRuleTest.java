package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyHeadcountPlanQuotaRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        LegacyHeadcountPlanQuotaRequiredCurrencyRule rule = new LegacyHeadcountPlanQuotaRequiredCurrencyRule("legacy headcount plan quota needs a value");
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
