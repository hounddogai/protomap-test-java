package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CreditLineRecordRequiredNameRule rule = new CreditLineRecordRequiredNameRule("credit line record needs an entry");
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
