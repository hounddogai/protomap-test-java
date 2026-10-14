package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackContractRecordRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        FallbackContractRecordRequiredNameRule rule = new FallbackContractRecordRequiredNameRule("fallback contract record needs a value");
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
