package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCreditLineScoreInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        StrictCreditLineScoreInvoiceRefLengthRule rule = new StrictCreditLineScoreInvoiceRefLengthRule(16);
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("x", "y");
        item.setInvoiceRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
