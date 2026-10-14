package com.acme.finance.regreport.attestation.slot;

import java.util.ArrayList;
import java.util.List;

public final class AttestationCheckpointRules {
    private AttestationCheckpointRules() {}

    public static AttestationCheckpointValidator defaultAttestationCheckpointValidator() {
        return new AttestationCheckpointValidator(
                new ArrayList<>(List.of(
                        new AttestationCheckpointCodePrefixRule("OPS"),
                        new AttestationCheckpointRequiredGlAccountRule("attestation checkpoint needs this field"),
                        new AttestationCheckpointGlAccountLengthRule(120),
                        new AttestationCheckpointRequiredLabelRule("attestation checkpoint needs an entry"),
                        new AttestationCheckpointPriorityRangeRule(120, 86400))));
    }
}
