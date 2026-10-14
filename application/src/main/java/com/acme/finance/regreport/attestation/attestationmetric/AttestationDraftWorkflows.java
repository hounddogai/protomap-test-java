package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationDraftWorkflows {
    private AttestationDraftWorkflows() {}

    public static AttestationDraftManager newAttestationDraftManager(AttestationDraftStore store, Clock clock) {
        return new AttestationDraftManager(
                store,
                AttestationDraftRules.defaultAttestationDraftValidator(),
                clock,
                new ArrayList<>(),
                AttestationDraftEngines.defaultAttestationDraftEngine());
    }
}
