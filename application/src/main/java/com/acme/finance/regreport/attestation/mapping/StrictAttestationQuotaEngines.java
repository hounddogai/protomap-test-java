package com.acme.finance.regreport.attestation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationQuotaEngines {
    private StrictAttestationQuotaEngines() {}

    public static StrictAttestationQuotaEngine defaultStrictAttestationQuotaEngine() {
        return new StrictAttestationQuotaEngine(
                new ArrayList<>(List.of(
                        new TieredStrictAttestationQuotaAdjuster(
                                new ArrayList<>(List.of(6261.0, 9918.0)),
                                new ArrayList<>(List.of(0.82, 1.02))),
                        new PercentStrictAttestationQuotaAdjuster(-2.9),
                        new StrictAttestationQuotaFxRateOffsetAdjuster(0.75),
                        new CapStrictAttestationQuotaAdjuster(27658.0))),
                new ArrayList<>(),
                4.3,
                52180.3);
    }
}
