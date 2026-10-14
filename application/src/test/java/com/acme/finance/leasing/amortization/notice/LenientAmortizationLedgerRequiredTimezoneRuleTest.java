package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientAmortizationLedgerRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        LenientAmortizationLedgerRequiredTimezoneRule rule = new LenientAmortizationLedgerRequiredTimezoneRule("lenient amortization ledger needs this field");
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
