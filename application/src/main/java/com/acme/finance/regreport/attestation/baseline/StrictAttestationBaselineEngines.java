package com.acme.finance.regreport.attestation.baseline;

import java.util.ArrayList;
import java.util.List;

public final class StrictAttestationBaselineEngines {
    private StrictAttestationBaselineEngines() {}

    public static StrictAttestationBaselineEngine defaultStrictAttestationBaselineEngine() {
        return new StrictAttestationBaselineEngine(
                new ArrayList<>(List.of(
                        new StrictAttestationBaselineCeilingOffsetAdjuster(1.37),
                        new PercentStrictAttestationBaselineAdjuster(-20.4),
                        new CapStrictAttestationBaselineAdjuster(30457.0),
                        new TieredStrictAttestationBaselineAdjuster(
                                new ArrayList<>(List.of(2543.0, 6504.0, 6860.0, 7289.0)),
                                new ArrayList<>(List.of(1.18, 0.85, 0.91, 1.03))))),
                new ArrayList<>(),
                1.4,
                18600.6);
    }
}
