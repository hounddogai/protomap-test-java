package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAttestationPolicyRules {
    private AdaptiveAttestationPolicyRules() {}

    public static AdaptiveAttestationPolicyValidator defaultAdaptiveAttestationPolicyValidator() {
        return new AdaptiveAttestationPolicyValidator(
                new ArrayList<>(List.of(
                        new AdaptiveAttestationPolicyRequiredCodeRule("adaptive attestation policy needs a value"),
                        new AdaptiveAttestationPolicySequenceRangeRule(3600, 86400),
                        new AdaptiveAttestationPolicyAllowedSegmentRule(new ArrayList<>(List.of("regional", "batched"))))));
    }
}
