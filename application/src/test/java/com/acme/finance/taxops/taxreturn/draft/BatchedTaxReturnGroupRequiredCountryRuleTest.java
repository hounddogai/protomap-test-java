package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        BatchedTaxReturnGroupRequiredCountryRule rule = new BatchedTaxReturnGroupRequiredCountryRule("batched tax return group needs an entry");
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
