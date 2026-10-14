package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnNoticeRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TaxReturnNoticeRequiredNameRule rule = new TaxReturnNoticeRequiredNameRule("tax return notice needs this field");
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
