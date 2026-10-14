package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationQuotaThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        EliminationQuotaThresholdRangeRule rule = new EliminationQuotaThresholdRangeRule(9.0, 958.5);
        EliminationQuota item = EliminationQuotas.newEliminationQuota("x", "y");
        item.setThreshold(960.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
