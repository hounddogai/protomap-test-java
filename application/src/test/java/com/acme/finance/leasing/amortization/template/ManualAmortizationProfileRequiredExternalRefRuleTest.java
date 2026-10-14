package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualAmortizationProfileRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ManualAmortizationProfileRequiredExternalRefRule rule = new ManualAmortizationProfileRequiredExternalRefRule("manual amortization profile needs an entry");
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
