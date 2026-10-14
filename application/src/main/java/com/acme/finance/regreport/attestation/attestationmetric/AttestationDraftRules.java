package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.ArrayList;
import java.util.List;

public final class AttestationDraftRules {
    private AttestationDraftRules() {}

    public static AttestationDraftValidator defaultAttestationDraftValidator() {
        return new AttestationDraftValidator(
                new ArrayList<>(List.of(
                        new AttestationDraftNameLengthRule(80),
                        new AttestationDraftCodePrefixRule("OPS"),
                        new AttestationDraftDurationMinutesRangeRule(16, 3600),
                        new AttestationDraftRequiredNameRule("attestation draft needs this field"))));
    }
}
