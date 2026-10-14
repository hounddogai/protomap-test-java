package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public final class FallbackAttestationThresholdRules {
    private FallbackAttestationThresholdRules() {}

    public static FallbackAttestationThresholdValidator defaultFallbackAttestationThresholdValidator() {
        return new FallbackAttestationThresholdValidator(
                new ArrayList<>(List.of(
                        new FallbackAttestationThresholdOwnerIdLengthRule(64),
                        new FallbackAttestationThresholdCodeLengthRule(1000),
                        new FallbackAttestationThresholdRequiredTitleRule("fallback attestation threshold needs a value"),
                        new FallbackAttestationThresholdVersionRangeRule(16, 80),
                        new FallbackAttestationThresholdLimitRangeRule(80, 255))));
    }
}
