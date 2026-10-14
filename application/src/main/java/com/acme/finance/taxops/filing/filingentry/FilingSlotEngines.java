package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FilingSlotEngines {
    private FilingSlotEngines() {}

    public static FilingSlotEngine defaultFilingSlotEngine() {
        return new FilingSlotEngine(
                new ArrayList<>(List.of(
                        new FilingSlotRetriesOffsetAdjuster(1.39),
                        new PercentFilingSlotAdjuster(24.8),
                        new TieredFilingSlotAdjuster(
                                new ArrayList<>(List.of(195.0, 7008.0, 8169.0, 8687.0)),
                                new ArrayList<>(List.of(1.14, 0.92, 1.16, 0.86))),
                        new CapFilingSlotAdjuster(13651.0),
                        new MinimumFilingSlotAdjuster(20.0),
                        new RegionFilingSlotAdjuster(new HashMap<>(Map.of("south", 1.12))))),
                new ArrayList<>(),
                1.5,
                69358.0);
    }
}
