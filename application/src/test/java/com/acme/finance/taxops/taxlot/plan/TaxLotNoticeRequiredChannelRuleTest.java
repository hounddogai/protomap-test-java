package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotNoticeRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TaxLotNoticeRequiredChannelRule rule = new TaxLotNoticeRequiredChannelRule("tax lot notice needs an entry");
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
