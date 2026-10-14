package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AttestationQuotaWorkflows {
    private AttestationQuotaWorkflows() {}

    public static AttestationQuotaDesk newAttestationQuotaDesk(AttestationQuotaStore store, Clock clock, Registry flags) {
        return new AttestationQuotaDesk(
                store,
                AttestationQuotaRules.defaultAttestationQuotaValidator(),
                clock,
                new ArrayList<>(),
                AttestationQuotaEngines.defaultAttestationQuotaEngine(flags));
    }
}
