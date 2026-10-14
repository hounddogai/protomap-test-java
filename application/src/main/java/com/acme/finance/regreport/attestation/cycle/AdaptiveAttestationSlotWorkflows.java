package com.acme.finance.regreport.attestation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveAttestationSlotWorkflows {
    private AdaptiveAttestationSlotWorkflows() {}

    public static AdaptiveAttestationSlotManager newAdaptiveAttestationSlotManager(AdaptiveAttestationSlotStore store, Clock clock) {
        return new AdaptiveAttestationSlotManager(
                store,
                AdaptiveAttestationSlotRules.defaultAdaptiveAttestationSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
