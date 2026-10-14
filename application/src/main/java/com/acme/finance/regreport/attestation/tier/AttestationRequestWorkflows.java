package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationRequestWorkflows {
    private AttestationRequestWorkflows() {}

    public static AttestationRequestDesk newAttestationRequestDesk(AttestationRequestStore store, Clock clock, Registry flags) {
        return new AttestationRequestDesk(
                store,
                AttestationRequestRules.defaultAttestationRequestValidator(),
                clock,
                new ArrayList<>(),
                AttestationRequestEngines.defaultAttestationRequestEngine(flags));
    }
}
