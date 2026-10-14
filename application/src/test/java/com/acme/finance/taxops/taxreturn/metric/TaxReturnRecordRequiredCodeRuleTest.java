package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxReturnRecordRequiredCodeRule rule = new TaxReturnRecordRequiredCodeRule("tax return record needs an entry");
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
