package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotRecordRequiredCodeRule rule = new TaxLotRecordRequiredCodeRule("tax lot record needs this field");
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
