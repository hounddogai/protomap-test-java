package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public final class AttestationProfileRules {
    private AttestationProfileRules() {}

    public static AttestationProfileValidator defaultAttestationProfileValidator() {
        return new AttestationProfileValidator(
                new ArrayList<>(List.of(
                        new AttestationProfileCodeLengthRule(64),
                        new AttestationProfileCeilingRangeRule(5.7, 4723.6),
                        new AttestationProfileRequiredTitleRule("attestation profile needs this field"),
                        new AttestationProfileAllowedTitleRule(new ArrayList<>()))));
    }
}
