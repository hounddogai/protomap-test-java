package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationManifestRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        PerformanceObligationManifestRequiredCounterpartyRule rule = new PerformanceObligationManifestRequiredCounterpartyRule(
                "performance obligation manifest needs a value");
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
