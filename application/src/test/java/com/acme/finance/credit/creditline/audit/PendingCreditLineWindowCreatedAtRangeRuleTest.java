package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineWindowCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        PendingCreditLineWindowCreatedAtRangeRule rule = new PendingCreditLineWindowCreatedAtRangeRule(255, 3600);
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
