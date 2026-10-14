package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureQuotaPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ExposureQuotaPrincipalRangeRule rule = new ExposureQuotaPrincipalRangeRule(0.7, 3758.9);
        ExposureQuota item = ExposureQuotas.newExposureQuota("x", "y");
        item.setPrincipal(3760.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
