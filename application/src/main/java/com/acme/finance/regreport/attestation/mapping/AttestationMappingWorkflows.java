package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationMappingWorkflows {
    private AttestationMappingWorkflows() {}

    public static AttestationMappingDesk newAttestationMappingDesk(AttestationMappingStore store, Clock clock) {
        return new AttestationMappingDesk(
                store,
                AttestationMappingRules.defaultAttestationMappingValidator(),
                clock,
                new ArrayList<>());
    }
}
