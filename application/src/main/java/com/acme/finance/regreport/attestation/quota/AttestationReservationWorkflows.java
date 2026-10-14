package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationReservationWorkflows {
    private AttestationReservationWorkflows() {}

    public static AttestationReservationDesk newAttestationReservationDesk(AttestationReservationStore store, Clock clock) {
        return new AttestationReservationDesk(
                store,
                AttestationReservationRules.defaultAttestationReservationValidator(),
                clock,
                new ArrayList<>(),
                AttestationReservationEngines.defaultAttestationReservationEngine());
    }
}
