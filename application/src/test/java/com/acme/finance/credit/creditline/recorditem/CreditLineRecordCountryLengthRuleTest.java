package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineRecordCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        CreditLineRecordCountryLengthRule rule = new CreditLineRecordCountryLengthRule(255);
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("x", "y");
        item.setCountry("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
