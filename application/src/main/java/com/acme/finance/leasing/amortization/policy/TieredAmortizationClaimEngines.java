package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public final class TieredAmortizationClaimEngines {
    private TieredAmortizationClaimEngines() {}

    public static TieredAmortizationClaimEngine defaultTieredAmortizationClaimEngine() {
        return new TieredAmortizationClaimEngine(
                new ArrayList<>(List.of(
                        new CapTieredAmortizationClaimAdjuster(22823.0),
                        new TieredTieredAmortizationClaimAdjuster(
                                new ArrayList<>(List.of(4216.0, 9098.0)),
                                new ArrayList<>(List.of(0.84, 1.0))),
                        new MinimumTieredAmortizationClaimAdjuster(26.5),
                        new TieredAmortizationClaimValueDateOffsetAdjuster(0.61),
                        new PercentTieredAmortizationClaimAdjuster(12.7))),
                new ArrayList<>(),
                1.6,
                13359.3);
    }
}
