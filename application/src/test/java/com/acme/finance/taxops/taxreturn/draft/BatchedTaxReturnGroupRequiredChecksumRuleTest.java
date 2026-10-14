package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        BatchedTaxReturnGroupRequiredChecksumRule rule = new BatchedTaxReturnGroupRequiredChecksumRule("batched tax return group needs an entry");
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
