package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AttestationMilestoneWorkflows {
    private AttestationMilestoneWorkflows() {}

    public static AttestationMilestoneManager newAttestationMilestoneManager(AttestationMilestoneStore store, Clock clock) {
        return new AttestationMilestoneManager(
                store,
                AttestationMilestoneRules.defaultAttestationMilestoneValidator(),
                clock,
                new ArrayList<>());
    }
}
