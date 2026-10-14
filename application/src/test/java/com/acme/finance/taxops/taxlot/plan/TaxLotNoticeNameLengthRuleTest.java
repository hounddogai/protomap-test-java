package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotNoticeNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TaxLotNoticeNameLengthRule rule = new TaxLotNoticeNameLengthRule(255);
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
