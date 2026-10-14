package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        StrictTaxReturnPolicyApprovalLimitRangeRule rule = new StrictTaxReturnPolicyApprovalLimitRangeRule(8.3, 736.7);
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("x", "y");
        item.setApprovalLimit(738.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
