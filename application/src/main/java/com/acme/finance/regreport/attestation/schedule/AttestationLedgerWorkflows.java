package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationLedgerWorkflows {
    private AttestationLedgerWorkflows() {}

    public static AttestationLedgerWorkflow newAttestationLedgerWorkflow(AttestationLedgerStore store, Clock clock) {
        return new AttestationLedgerWorkflow(
                store,
                AttestationLedgerRules.defaultAttestationLedgerValidator(),
                clock,
                new ArrayList<>());
    }
}
