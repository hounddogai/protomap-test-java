package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationVarianceWorkflows {
    private AttestationVarianceWorkflows() {}

    public static AttestationVarianceWorkflow newAttestationVarianceWorkflow(AttestationVarianceStore store, Clock clock, Registry flags) {
        return new AttestationVarianceWorkflow(
                store,
                AttestationVarianceRules.defaultAttestationVarianceValidator(),
                clock,
                new ArrayList<>(),
                AttestationVarianceEngines.defaultAttestationVarianceEngine(flags));
    }
}
