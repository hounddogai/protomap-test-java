package com.acme.finance.leasing.amortization.amortizationoverride;

import java.util.ArrayList;
import java.util.List;

public final class ManualAmortizationBundleEngines {
    private ManualAmortizationBundleEngines() {}

    public static ManualAmortizationBundleEngine defaultManualAmortizationBundleEngine() {
        return new ManualAmortizationBundleEngine(
                new ArrayList<>(List.of(
                        new PercentManualAmortizationBundleAdjuster(-17.4),
                        new RoundingManualAmortizationBundleAdjuster(0.25),
                        new MinimumManualAmortizationBundleAdjuster(32.3),
                        new TieredManualAmortizationBundleAdjuster(
                                new ArrayList<>(List.of(3588.0, 4595.0)),
                                new ArrayList<>(List.of(0.81, 1.02))),
                        new ManualAmortizationBundleInterestRateOffsetAdjuster(0.04))),
                new ArrayList<>(),
                1.2,
                8298.6);
    }
}
