package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCreditLineWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingCreditLineWindowRequiredCodeRule rule = new PendingCreditLineWindowRequiredCodeRule("pending credit line window needs a value");
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
