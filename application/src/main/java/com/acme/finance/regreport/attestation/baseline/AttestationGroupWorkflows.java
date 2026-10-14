package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationGroupWorkflows {
    private AttestationGroupWorkflows() {}

    public static AttestationGroupService newAttestationGroupService(AttestationGroupStore store, Clock clock) {
        return new AttestationGroupService(
                store,
                AttestationGroupRules.defaultAttestationGroupValidator(),
                clock,
                new ArrayList<>());
    }
}
