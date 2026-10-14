package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WithholdingLedgerRequiredLabelRule rule = new WithholdingLedgerRequiredLabelRule("withholding ledger needs this field");
        WithholdingLedger item = WithholdingLedgers.newWithholdingLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
