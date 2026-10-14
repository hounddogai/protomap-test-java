package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveAttestationPolicyWorkflows {
    private AdaptiveAttestationPolicyWorkflows() {}

    public static AdaptiveAttestationPolicyCoordinator newAdaptiveAttestationPolicyCoordinator(AdaptiveAttestationPolicyStore store, Clock clock, Registry flags) {
        return new AdaptiveAttestationPolicyCoordinator(
                store,
                AdaptiveAttestationPolicyRules.defaultAdaptiveAttestationPolicyValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveAttestationPolicyEngines.defaultAdaptiveAttestationPolicyEngine(flags));
    }
}
