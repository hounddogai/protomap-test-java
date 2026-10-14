package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class BatchedAttestationTargetWorkflows {
    private BatchedAttestationTargetWorkflows() {}

    public static BatchedAttestationTargetCoordinator newBatchedAttestationTargetCoordinator(BatchedAttestationTargetStore store, Clock clock, Registry flags) {
        return new BatchedAttestationTargetCoordinator(
                store,
                BatchedAttestationTargetRules.defaultBatchedAttestationTargetValidator(),
                clock,
                new ArrayList<>(),
                BatchedAttestationTargetEngines.defaultBatchedAttestationTargetEngine(flags));
    }
}
