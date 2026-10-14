package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PendingAttestationCheckpointRules {
    private PendingAttestationCheckpointRules() {}

    public static PendingAttestationCheckpointValidator defaultPendingAttestationCheckpointValidator() {
        return new PendingAttestationCheckpointValidator(
                new ArrayList<>(List.of(
                        new PendingAttestationCheckpointCodeLengthRule(32),
                        new PendingAttestationCheckpointRequiredUnitRule("pending attestation checkpoint needs this field"),
                        new PendingAttestationCheckpointRequiredSegmentRule("pending attestation checkpoint needs a value"))));
    }
}
