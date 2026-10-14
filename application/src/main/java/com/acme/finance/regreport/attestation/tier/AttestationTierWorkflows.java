package com.acme.finance.regreport.attestation.tier;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationTierWorkflows {
    private AttestationTierWorkflows() {}

    public static AttestationTierManager newAttestationTierManager(AttestationTierStore store, Clock clock, Registry flags) {
        return new AttestationTierManager(
                store,
                AttestationTierRules.defaultAttestationTierValidator(),
                clock,
                new ArrayList<>(),
                AttestationTierEngines.defaultAttestationTierEngine(flags));
    }
}
