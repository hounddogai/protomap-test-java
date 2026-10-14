package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingAttestationOverrideWorkflows {
    private RollingAttestationOverrideWorkflows() {}

    public static RollingAttestationOverrideCoordinator newRollingAttestationOverrideCoordinator(RollingAttestationOverrideStore store, Clock clock) {
        return new RollingAttestationOverrideCoordinator(
                store,
                RollingAttestationOverrideRules.defaultRollingAttestationOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}
