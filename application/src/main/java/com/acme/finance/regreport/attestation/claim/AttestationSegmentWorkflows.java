package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationSegmentWorkflows {
    private AttestationSegmentWorkflows() {}

    public static AttestationSegmentDesk newAttestationSegmentDesk(AttestationSegmentStore store, Clock clock, Registry flags) {
        return new AttestationSegmentDesk(
                store,
                AttestationSegmentRules.defaultAttestationSegmentValidator(),
                clock,
                new ArrayList<>(),
                AttestationSegmentEngines.defaultAttestationSegmentEngine(flags));
    }
}
