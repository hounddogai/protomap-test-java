package com.acme.finance.leasing.amortization.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientAmortizationClaimEngines {
    private LenientAmortizationClaimEngines() {}

    public static LenientAmortizationClaimEngine defaultLenientAmortizationClaimEngine(Registry flags) {
        return new LenientAmortizationClaimEngine(
                new ArrayList<>(List.of(
                        new LenientAmortizationClaimLimitOffsetAdjuster(1.79),
                        new MinimumLenientAmortizationClaimAdjuster(7.5),
                        new TieredLenientAmortizationClaimAdjuster(
                                new ArrayList<>(List.of(45.0, 1486.0, 3510.0, 7427.0)),
                                new ArrayList<>(List.of(1.13, 0.83, 1.19, 0.81))),
                        new PercentLenientAmortizationClaimAdjuster(-16.5),
                        new RoundingLenientAmortizationClaimAdjuster(0.25),
                        new FlaggedLenientAmortizationClaimAdjuster(flags, "lenient-amortization-claim-capped", -5.8))),
                new ArrayList<>(),
                3.7,
                24537.9);
    }
}
