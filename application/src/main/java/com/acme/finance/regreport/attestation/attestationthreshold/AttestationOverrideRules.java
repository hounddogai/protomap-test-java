package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationOverrideRules {
    private AttestationOverrideRules() {}

    public static AttestationOverrideValidator defaultAttestationOverrideValidator() {
        return new AttestationOverrideValidator(
                new ArrayList<>(List.of(
                        new AttestationOverrideCurrencyLengthRule(86400),
                        new AttestationOverrideCodeLengthRule(255),
                        new AttestationOverrideCapacityRangeRule(3600, 86400),
                        new AttestationOverrideRequiredNotesRule("attestation override needs a value"))));
    }
}
