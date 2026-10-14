package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationBundleRules {
    private AttestationBundleRules() {}

    public static AttestationBundleValidator defaultAttestationBundleValidator() {
        return new AttestationBundleValidator(
                new ArrayList<>(List.of(
                        new AttestationBundleTitleLengthRule(16),
                        new AttestationBundleTagsLimitRule(1000, new ArrayList<>()),
                        new AttestationBundleRequiredCodeRule("attestation bundle needs a value"),
                        new AttestationBundleAllowedCodeRule(new ArrayList<>(List.of("batched"))))));
    }
}
