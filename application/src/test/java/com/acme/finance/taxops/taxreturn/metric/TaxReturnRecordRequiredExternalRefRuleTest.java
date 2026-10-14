package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRecordRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        TaxReturnRecordRequiredExternalRefRule rule = new TaxReturnRecordRequiredExternalRefRule("tax return record needs this field");
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
