package com.acme.finance.regreport.attestation.threshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationThresholdRules {
    private AttestationThresholdRules() {}

    public static AttestationThresholdValidator defaultAttestationThresholdValidator() {
        return new AttestationThresholdValidator(
                new ArrayList<>(List.of(
                        new AttestationThresholdCeilingRangeRule(8.3, 1553.2),
                        new AttestationThresholdRequiredCodeRule("attestation threshold needs a value"),
                        new AttestationThresholdTitleLengthRule(120),
                        new AttestationThresholdTimezoneLengthRule(1000),
                        new AttestationThresholdAllowedOwnerIdRule(new ArrayList<>(List.of("default", "weighted"))))));
    }
}
