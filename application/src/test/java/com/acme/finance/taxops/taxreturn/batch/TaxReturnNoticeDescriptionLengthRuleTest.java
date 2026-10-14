package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnNoticeDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        TaxReturnNoticeDescriptionLengthRule rule = new TaxReturnNoticeDescriptionLengthRule(86400);
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
