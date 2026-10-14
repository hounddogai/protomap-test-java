package com.acme.finance.regreport.attestation.baseline;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictAttestationBaselineWorkflows {
    private StrictAttestationBaselineWorkflows() {}

    public static StrictAttestationBaselineDesk newStrictAttestationBaselineDesk(StrictAttestationBaselineStore store, Clock clock) {
        return new StrictAttestationBaselineDesk(
                store,
                StrictAttestationBaselineRules.defaultStrictAttestationBaselineValidator(),
                clock,
                new ArrayList<>(),
                StrictAttestationBaselineEngines.defaultStrictAttestationBaselineEngine());
    }
}
