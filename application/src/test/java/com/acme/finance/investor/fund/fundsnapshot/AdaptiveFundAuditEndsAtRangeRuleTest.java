package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveFundAuditEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        AdaptiveFundAuditEndsAtRangeRule rule = new AdaptiveFundAuditEndsAtRangeRule(16, 16);
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("x", "y");
        item.setEndsAt(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
