package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryTaxLotThresholdEngines {
    private PrimaryTaxLotThresholdEngines() {}

    public static PrimaryTaxLotThresholdEngine defaultPrimaryTaxLotThresholdEngine(Registry flags) {
        return new PrimaryTaxLotThresholdEngine(
                new ArrayList<>(List.of(
                        new FlaggedPrimaryTaxLotThresholdAdjuster(flags, "primary-tax-lot-threshold-scheduled", -8.8),
                        new PrimaryTaxLotThresholdRetriesOffsetAdjuster(0.6),
                        new RoundingPrimaryTaxLotThresholdAdjuster(0.25),
                        new ChannelPrimaryTaxLotThresholdAdjuster(new HashMap<>(Map.of("west", 1.39, "retail", 1.39))),
                        new TieredPrimaryTaxLotThresholdAdjuster(
                                new ArrayList<>(List.of(757.0, 9911.0)),
                                new ArrayList<>(List.of(0.81, 1.15))),
                        new MinimumPrimaryTaxLotThresholdAdjuster(10.4))),
                new ArrayList<>(),
                0.7,
                38653.5);
    }
}
