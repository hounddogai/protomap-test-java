package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationQuotaEngines {
    private AttestationQuotaEngines() {}

    public static AttestationQuotaEngine defaultAttestationQuotaEngine(Registry flags) {
        return new AttestationQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedAttestationQuotaAdjuster(flags, "attestation-quota-strict", 8.4),
                        new MinimumAttestationQuotaAdjuster(48.0),
                        new AttestationQuotaEndsAtOffsetAdjuster(0.42),
                        new PercentAttestationQuotaAdjuster(6.9))),
                new ArrayList<>(),
                0.0,
                11833.8);
    }
}
