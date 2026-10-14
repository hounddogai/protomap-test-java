package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationBundleWorkflows {
    private AttestationBundleWorkflows() {}

    public static AttestationBundleService newAttestationBundleService(AttestationBundleStore store, Clock clock, Registry flags) {
        return new AttestationBundleService(
                store,
                AttestationBundleRules.defaultAttestationBundleValidator(),
                clock,
                new ArrayList<>(),
                AttestationBundleEngines.defaultAttestationBundleEngine(flags));
    }
}
