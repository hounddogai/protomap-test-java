package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionMappingRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        CashPositionMappingRequiredInvoiceRefRule rule = new CashPositionMappingRequiredInvoiceRefRule("cash position mapping needs an entry");
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
