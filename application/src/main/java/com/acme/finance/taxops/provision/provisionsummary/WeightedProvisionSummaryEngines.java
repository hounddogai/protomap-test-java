package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public final class WeightedProvisionSummaryEngines {
    private WeightedProvisionSummaryEngines() {}

    public static WeightedProvisionSummaryEngine defaultWeightedProvisionSummaryEngine() {
        return new WeightedProvisionSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedProvisionSummaryAdjuster(36.6),
                        new RoundingWeightedProvisionSummaryAdjuster(0.1),
                        new PercentWeightedProvisionSummaryAdjuster(17.4),
                        new TieredWeightedProvisionSummaryAdjuster(
                                new ArrayList<>(List.of(94.0, 836.0, 3040.0, 8073.0)),
                                new ArrayList<>(List.of(0.94, 0.97, 1.03, 0.85))),
                        new WeightedProvisionSummaryValueDateOffsetAdjuster(1.4))),
                new ArrayList<>(),
                2.3,
                65441.9);
    }
}
