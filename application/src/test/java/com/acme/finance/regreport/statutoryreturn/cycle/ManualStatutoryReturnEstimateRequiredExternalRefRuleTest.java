package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnEstimateRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        ManualStatutoryReturnEstimateRequiredExternalRefRule rule = new ManualStatutoryReturnEstimateRequiredExternalRefRule(
                "manual statutory return estimate needs an entry");
        ManualStatutoryReturnEstimate item = ManualStatutoryReturnEstimates.newManualStatutoryReturnEstimate("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
