package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotNoticeRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        TaxLotNoticeRequiredSourceRule rule = new TaxLotNoticeRequiredSourceRule("tax lot notice needs an entry");
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
