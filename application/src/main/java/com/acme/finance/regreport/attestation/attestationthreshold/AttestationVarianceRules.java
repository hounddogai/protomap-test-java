package com.acme.finance.regreport.attestation.attestationthreshold;

import java.util.ArrayList;
import java.util.List;

public final class AttestationVarianceRules {
    private AttestationVarianceRules() {}

    public static AttestationVarianceValidator defaultAttestationVarianceValidator() {
        return new AttestationVarianceValidator(
                new ArrayList<>(List.of(
                        new AttestationVarianceCodePrefixRule("ACM"),
                        new AttestationVarianceRequiredCodeRule("attestation variance needs a value"),
                        new AttestationVariancePhoneLengthRule(255),
                        new AttestationVarianceRequiredLedgerCodeRule("attestation variance needs this field"))));
    }
}
