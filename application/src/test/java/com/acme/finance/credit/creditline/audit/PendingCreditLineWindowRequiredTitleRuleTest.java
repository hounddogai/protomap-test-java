package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCreditLineWindowRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PendingCreditLineWindowRequiredTitleRule rule = new PendingCreditLineWindowRequiredTitleRule("pending credit line window needs a value");
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
