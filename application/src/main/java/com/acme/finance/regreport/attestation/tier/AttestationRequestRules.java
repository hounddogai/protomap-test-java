package com.acme.finance.regreport.attestation.tier;

import java.util.ArrayList;
import java.util.List;

public final class AttestationRequestRules {
    private AttestationRequestRules() {}

    public static AttestationRequestValidator defaultAttestationRequestValidator() {
        return new AttestationRequestValidator(
                new ArrayList<>(List.of(
                        new AttestationRequestTitleLengthRule(255),
                        new AttestationRequestRequiredCodeRule("attestation request needs this field"),
                        new AttestationRequestArchivedGuardRule(3.6),
                        new AttestationRequestRequiredCategoryRule("attestation request needs this field"))));
    }
}
