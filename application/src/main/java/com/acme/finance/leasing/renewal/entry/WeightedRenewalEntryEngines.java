package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedRenewalEntryEngines {
    private WeightedRenewalEntryEngines() {}

    public static WeightedRenewalEntryEngine defaultWeightedRenewalEntryEngine() {
        return new WeightedRenewalEntryEngine(
                new ArrayList<>(List.of(
                        new TitleWeightedRenewalEntryAdjuster(
                                new HashMap<>(Map.of("south", 0.94, "online", 0.78, "north", 1.19))),
                        new TieredWeightedRenewalEntryAdjuster(
                                new ArrayList<>(List.of(1167.0, 5617.0, 6646.0)),
                                new ArrayList<>(List.of(1.19, 0.9, 1.07))),
                        new PercentWeightedRenewalEntryAdjuster(-22.5),
                        new RoundingWeightedRenewalEntryAdjuster(1.0))),
                new ArrayList<>(),
                3.7,
                37147.6);
    }
}
