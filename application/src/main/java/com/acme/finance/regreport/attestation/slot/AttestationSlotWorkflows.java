package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationSlotWorkflows {
    private AttestationSlotWorkflows() {}

    public static AttestationSlotCoordinator newAttestationSlotCoordinator(AttestationSlotStore store, Clock clock) {
        return new AttestationSlotCoordinator(
                store,
                AttestationSlotRules.defaultAttestationSlotValidator(),
                clock,
                new ArrayList<>(),
                AttestationSlotEngines.defaultAttestationSlotEngine());
    }
}
