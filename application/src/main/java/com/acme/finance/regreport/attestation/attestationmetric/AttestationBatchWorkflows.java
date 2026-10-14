package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationBatchWorkflows {
    private AttestationBatchWorkflows() {}

    public static AttestationBatchCoordinator newAttestationBatchCoordinator(AttestationBatchStore store, Clock clock) {
        return new AttestationBatchCoordinator(
                store,
                AttestationBatchRules.defaultAttestationBatchValidator(),
                clock,
                new ArrayList<>());
    }
}
