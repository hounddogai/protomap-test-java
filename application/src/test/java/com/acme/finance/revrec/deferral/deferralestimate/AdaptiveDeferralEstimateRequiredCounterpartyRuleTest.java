package com.acme.finance.revrec.deferral.deferralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralEstimateRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        AdaptiveDeferralEstimateRequiredCounterpartyRule rule = new AdaptiveDeferralEstimateRequiredCounterpartyRule("adaptive deferral estimate needs an entry");
        AdaptiveDeferralEstimate item = AdaptiveDeferralEstimates.newAdaptiveDeferralEstimate("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
