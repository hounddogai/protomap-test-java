package com.acme.finance.regreport.attestation.allocation;

import java.util.ArrayList;
import java.util.List;

public final class AttestationManifestRules {
    private AttestationManifestRules() {}

    public static AttestationManifestValidator defaultAttestationManifestValidator() {
        return new AttestationManifestValidator(
                new ArrayList<>(List.of(
                        new AttestationManifestRequiredLabelRule("attestation manifest needs a value"),
                        new AttestationManifestRequiredTimezoneRule("attestation manifest needs this field"),
                        new AttestationManifestRequiredCodeRule("attestation manifest needs this field"))));
    }
}
