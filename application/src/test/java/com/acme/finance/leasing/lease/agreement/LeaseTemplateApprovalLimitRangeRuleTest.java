package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTemplateApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        LeaseTemplateApprovalLimitRangeRule rule = new LeaseTemplateApprovalLimitRangeRule(1.3, 1994.4);
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("x", "y");
        item.setApprovalLimit(1995.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
