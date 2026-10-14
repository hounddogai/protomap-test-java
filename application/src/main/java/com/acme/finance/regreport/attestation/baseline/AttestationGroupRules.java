package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public final class AttestationGroupRules {
    private AttestationGroupRules() {}

    public static AttestationGroupValidator defaultAttestationGroupValidator() {
        return new AttestationGroupValidator(
                new ArrayList<>(List.of(
                        new AttestationGroupTitleLengthRule(80),
                        new AttestationGroupRequiredLabelRule("attestation group needs this field"),
                        new AttestationGroupNameLengthRule(3600))));
    }
}
