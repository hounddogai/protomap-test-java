package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedAttestationThresholdWorkflows {
    private CappedAttestationThresholdWorkflows() {}

    public static CappedAttestationThresholdWorkflow newCappedAttestationThresholdWorkflow(CappedAttestationThresholdStore store, Clock clock, Registry flags) {
        return new CappedAttestationThresholdWorkflow(
                store,
                CappedAttestationThresholdRules.defaultCappedAttestationThresholdValidator(),
                clock,
                new ArrayList<>(),
                CappedAttestationThresholdEngines.defaultCappedAttestationThresholdEngine(flags));
    }
}
