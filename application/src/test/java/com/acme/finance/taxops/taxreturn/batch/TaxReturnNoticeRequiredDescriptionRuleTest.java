package com.acme.finance.taxops.taxreturn.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnNoticeRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        TaxReturnNoticeRequiredDescriptionRule rule = new TaxReturnNoticeRequiredDescriptionRule("tax return notice needs this field");
        TaxReturnNotice item = TaxReturnNotices.newTaxReturnNotice("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
