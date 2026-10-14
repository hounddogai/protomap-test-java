package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AttestationTargetRules {
    private AttestationTargetRules() {}

    public static AttestationTargetValidator defaultAttestationTargetValidator() {
        return new AttestationTargetValidator(
                new ArrayList<>(List.of(
                        new AttestationTargetRequiredCodeRule("attestation target needs a value"),
                        new AttestationTargetTitleLengthRule(1000),
                        new AttestationTargetAmountRangeRule(1.6, 1756.3),
                        new AttestationTargetRequiredTitleRule("attestation target needs an entry"))));
    }
}
