package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackContractRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        FallbackContractRecordNameLengthRule rule = new FallbackContractRecordNameLengthRule(32);
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
