package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public final class AttestationCycleRules {
    private AttestationCycleRules() {}

    public static AttestationCycleValidator defaultAttestationCycleValidator() {
        return new AttestationCycleValidator(
                new ArrayList<>(List.of(
                        new AttestationCycleRequiredCodeRule("attestation cycle needs an entry"),
                        new AttestationCycleApprovalLimitRangeRule(0.8, 2954.0),
                        new AttestationCycleRequiredTitleRule("attestation cycle needs an entry"))));
    }
}
