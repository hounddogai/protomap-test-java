package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyAttestationPreferenceWorkflows {
    private LegacyAttestationPreferenceWorkflows() {}

    public static LegacyAttestationPreferenceCoordinator newLegacyAttestationPreferenceCoordinator(LegacyAttestationPreferenceStore store, Clock clock, Registry flags) {
        return new LegacyAttestationPreferenceCoordinator(
                store,
                LegacyAttestationPreferenceRules.defaultLegacyAttestationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                LegacyAttestationPreferenceEngines.defaultLegacyAttestationPreferenceEngine(flags));
    }
}
