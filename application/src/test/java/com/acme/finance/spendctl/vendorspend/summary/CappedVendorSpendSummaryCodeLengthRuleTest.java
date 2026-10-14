package com.acme.finance.spendctl.vendorspend.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedVendorSpendSummaryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedVendorSpendSummaryCodeLengthRule rule = new CappedVendorSpendSummaryCodeLengthRule(255);
        CappedVendorSpendSummary item = CappedVendorSpendSummaries.newCappedVendorSpendSummary("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
