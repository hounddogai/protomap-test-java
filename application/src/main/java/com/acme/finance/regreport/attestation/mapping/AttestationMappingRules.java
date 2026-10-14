package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class AttestationMappingRules {
    private AttestationMappingRules() {}

    public static AttestationMappingValidator defaultAttestationMappingValidator() {
        return new AttestationMappingValidator(
                new ArrayList<>(List.of(
                        new AttestationMappingAllowedSourceRule(new ArrayList<>(List.of("pending"))),
                        new AttestationMappingSourceLengthRule(64),
                        new AttestationMappingRequiredCodeRule("attestation mapping needs this field"),
                        new AttestationMappingCodeLengthRule(64))));
    }
}
