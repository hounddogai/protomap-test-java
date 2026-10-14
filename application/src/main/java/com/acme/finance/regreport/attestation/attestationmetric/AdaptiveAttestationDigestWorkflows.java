package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveAttestationDigestWorkflows {
    private AdaptiveAttestationDigestWorkflows() {}

    public static AdaptiveAttestationDigestWorkflow newAdaptiveAttestationDigestWorkflow(AdaptiveAttestationDigestStore store, Clock clock, Registry flags) {
        return new AdaptiveAttestationDigestWorkflow(
                store,
                AdaptiveAttestationDigestRules.defaultAdaptiveAttestationDigestValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveAttestationDigestEngines.defaultAdaptiveAttestationDigestEngine(flags));
    }
}
