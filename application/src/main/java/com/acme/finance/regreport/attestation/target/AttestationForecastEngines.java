package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AttestationForecastEngines {
    private AttestationForecastEngines() {}

    public static AttestationForecastEngine defaultAttestationForecastEngine(Registry flags) {
        return new AttestationForecastEngine(
                new ArrayList<>(List.of(
                        new CapAttestationForecastAdjuster(26908.0),
                        new AttestationForecastTenorDaysOffsetAdjuster(0.03),
                        new FlaggedAttestationForecastAdjuster(flags, "attestation-forecast-adaptive", -4.5))),
                new ArrayList<>(),
                2.5,
                93996.7);
    }
}
