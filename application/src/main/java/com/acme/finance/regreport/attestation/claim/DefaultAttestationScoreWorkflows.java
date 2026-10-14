package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultAttestationScoreWorkflows {
    private DefaultAttestationScoreWorkflows() {}

    public static DefaultAttestationScoreService newDefaultAttestationScoreService(DefaultAttestationScoreStore store, Clock clock) {
        return new DefaultAttestationScoreService(
                store,
                DefaultAttestationScoreRules.defaultDefaultAttestationScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
