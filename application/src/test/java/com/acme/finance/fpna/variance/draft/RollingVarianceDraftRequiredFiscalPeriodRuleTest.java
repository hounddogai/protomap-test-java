package com.acme.finance.fpna.variance.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingVarianceDraftRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RollingVarianceDraftRequiredFiscalPeriodRule rule = new RollingVarianceDraftRequiredFiscalPeriodRule("rolling variance draft needs a value");
        RollingVarianceDraft item = RollingVarianceDrafts.newRollingVarianceDraft("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
