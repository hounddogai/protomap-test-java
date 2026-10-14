package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRenewalGroupRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        BatchedRenewalGroupRequiredSourceRule rule = new BatchedRenewalGroupRequiredSourceRule("batched renewal group needs an entry");
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
