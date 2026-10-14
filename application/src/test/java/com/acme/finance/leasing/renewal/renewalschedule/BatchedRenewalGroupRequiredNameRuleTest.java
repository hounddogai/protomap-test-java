package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRenewalGroupRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        BatchedRenewalGroupRequiredNameRule rule = new BatchedRenewalGroupRequiredNameRule("batched renewal group needs an entry");
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
