package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotNoticeApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        TaxLotNoticeApprovalLimitRangeRule rule = new TaxLotNoticeApprovalLimitRangeRule(4.1, 4292.8);
        TaxLotNotice item = TaxLotNotices.newTaxLotNotice("x", "y");
        item.setApprovalLimit(4294.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
