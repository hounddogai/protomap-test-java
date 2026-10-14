package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationScheduleWorkflows {
    private AttestationScheduleWorkflows() {}

    public static AttestationScheduleDesk newAttestationScheduleDesk(AttestationScheduleStore store, Clock clock, Registry flags) {
        return new AttestationScheduleDesk(
                store,
                AttestationScheduleRules.defaultAttestationScheduleValidator(),
                clock,
                new ArrayList<>(),
                AttestationScheduleEngines.defaultAttestationScheduleEngine(flags));
    }
}
