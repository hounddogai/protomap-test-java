package com.acme.finance.investor.commitment.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualCommitmentRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualCommitmentRecordRequiredCodeRule rule = new ManualCommitmentRecordRequiredCodeRule("manual commitment record needs this field");
        ManualCommitmentRecord item = ManualCommitmentRecords.newManualCommitmentRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
