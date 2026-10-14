package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultAttestationClaimWorkflows {
    private DefaultAttestationClaimWorkflows() {}

    public static DefaultAttestationClaimDesk newDefaultAttestationClaimDesk(DefaultAttestationClaimStore store, Clock clock) {
        return new DefaultAttestationClaimDesk(
                store,
                DefaultAttestationClaimRules.defaultDefaultAttestationClaimValidator(),
                clock,
                new ArrayList<>(),
                DefaultAttestationClaimEngines.defaultDefaultAttestationClaimEngine());
    }
}
