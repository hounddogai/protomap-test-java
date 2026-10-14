package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class FallbackAttestationThresholdWorkflows {
    private FallbackAttestationThresholdWorkflows() {}

    public static FallbackAttestationThresholdWorkflow newFallbackAttestationThresholdWorkflow(FallbackAttestationThresholdStore store, Clock clock) {
        return new FallbackAttestationThresholdWorkflow(
                store,
                FallbackAttestationThresholdRules.defaultFallbackAttestationThresholdValidator(),
                clock,
                new ArrayList<>(),
                FallbackAttestationThresholdEngines.defaultFallbackAttestationThresholdEngine());
    }
}
