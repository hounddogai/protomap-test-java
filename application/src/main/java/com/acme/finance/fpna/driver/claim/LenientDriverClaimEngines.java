package com.acme.finance.fpna.driver.claim;

import java.util.ArrayList;
import java.util.List;

public final class LenientDriverClaimEngines {
    private LenientDriverClaimEngines() {}

    public static LenientDriverClaimEngine defaultLenientDriverClaimEngine() {
        return new LenientDriverClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientDriverClaimAdjuster(13.7),
                        new PercentLenientDriverClaimAdjuster(-5.2),
                        new RoundingLenientDriverClaimAdjuster(0.25))),
                new ArrayList<>(),
                1.6,
                49253.0);
    }
}
