package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCommitmentRecordRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ManualCommitmentRecordRequiredLocaleRule rule = new ManualCommitmentRecordRequiredLocaleRule("manual commitment record needs this field");
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
