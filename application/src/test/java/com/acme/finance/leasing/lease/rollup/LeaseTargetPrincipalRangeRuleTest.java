package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTargetPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        LeaseTargetPrincipalRangeRule rule = new LeaseTargetPrincipalRangeRule(5.0, 3784.8);
        LeaseTarget item = LeaseTargets.newLeaseTarget("x", "y");
        item.setPrincipal(3786.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
