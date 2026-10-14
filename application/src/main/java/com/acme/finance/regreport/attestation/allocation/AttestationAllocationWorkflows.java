package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationAllocationWorkflows {
    private AttestationAllocationWorkflows() {}

    public static AttestationAllocationDesk newAttestationAllocationDesk(AttestationAllocationStore store, Clock clock) {
        return new AttestationAllocationDesk(
                store,
                AttestationAllocationRules.defaultAttestationAllocationValidator(),
                clock,
                new ArrayList<>());
    }
}
