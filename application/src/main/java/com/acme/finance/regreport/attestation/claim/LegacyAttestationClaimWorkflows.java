package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyAttestationClaimWorkflows {
    private LegacyAttestationClaimWorkflows() {}

    public static LegacyAttestationClaimManager newLegacyAttestationClaimManager(LegacyAttestationClaimStore store, Clock clock, Registry flags) {
        return new LegacyAttestationClaimManager(
                store,
                LegacyAttestationClaimRules.defaultLegacyAttestationClaimValidator(),
                clock,
                new ArrayList<>(),
                LegacyAttestationClaimEngines.defaultLegacyAttestationClaimEngine(flags));
    }
}
