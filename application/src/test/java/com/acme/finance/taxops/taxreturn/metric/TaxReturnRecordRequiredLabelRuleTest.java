package com.acme.finance.taxops.taxreturn.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnRecordRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TaxReturnRecordRequiredLabelRule rule = new TaxReturnRecordRequiredLabelRule("tax return record needs a value");
        TaxReturnRecord item = TaxReturnRecords.newTaxReturnRecord("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
