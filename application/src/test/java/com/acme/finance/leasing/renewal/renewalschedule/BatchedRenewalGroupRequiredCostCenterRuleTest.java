package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedRenewalGroupRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        BatchedRenewalGroupRequiredCostCenterRule rule = new BatchedRenewalGroupRequiredCostCenterRule("batched renewal group needs an entry");
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
