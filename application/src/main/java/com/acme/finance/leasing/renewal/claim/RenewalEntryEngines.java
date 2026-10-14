package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;
import java.util.List;

public final class RenewalEntryEngines {
    private RenewalEntryEngines() {}

    public static RenewalEntryEngine defaultRenewalEntryEngine() {
        return new RenewalEntryEngine(
                new ArrayList<>(List.of(
                        new CapRenewalEntryAdjuster(26192.0),
                        new PercentRenewalEntryAdjuster(18.7),
                        new RoundingRenewalEntryAdjuster(0.25),
                        new TieredRenewalEntryAdjuster(
                                new ArrayList<>(List.of(889.0, 2684.0, 4741.0)),
                                new ArrayList<>(List.of(1.04, 1.18, 1.06))))),
                new ArrayList<>(),
                2.5,
                48377.7);
    }
}
