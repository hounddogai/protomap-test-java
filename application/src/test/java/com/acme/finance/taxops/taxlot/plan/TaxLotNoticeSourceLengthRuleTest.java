package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotNoticeSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        TaxLotNoticeSourceLengthRule rule = new TaxLotNoticeSourceLengthRule(3600);
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("x", "y");
        item.setSource("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
