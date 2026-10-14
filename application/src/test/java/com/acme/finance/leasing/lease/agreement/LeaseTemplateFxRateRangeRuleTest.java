package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTemplateFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        LeaseTemplateFxRateRangeRule rule = new LeaseTemplateFxRateRangeRule(10.0, 815.3);
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("x", "y");
        item.setFxRate(816.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
