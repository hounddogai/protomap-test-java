package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        BatchedTaxReturnGroupCountryLengthRule rule = new BatchedTaxReturnGroupCountryLengthRule(16);
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("x", "y");
        item.setCountry("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
