package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationDigestWorkflows {
    private AttestationDigestWorkflows() {}

    public static AttestationDigestDesk newAttestationDigestDesk(AttestationDigestStore store, Clock clock) {
        return new AttestationDigestDesk(
                store,
                AttestationDigestRules.defaultAttestationDigestValidator(),
                clock,
                new ArrayList<>());
    }
}
