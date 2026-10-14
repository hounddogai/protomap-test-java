package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public final class AttestationClaimRules {
    private AttestationClaimRules() {}

    public static AttestationClaimValidator defaultAttestationClaimValidator() {
        return new AttestationClaimValidator(
                new ArrayList<>(List.of(
                        new AttestationClaimTitleLengthRule(16),
                        new AttestationClaimRequiredCodeRule("attestation claim needs an entry"),
                        new AttestationClaimRequiredNameRule("attestation claim needs an entry"),
                        new AttestationClaimCapacityRangeRule(16, 3600))));
    }
}
