package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultStatutoryReturnSlotEngines {
    private DefaultStatutoryReturnSlotEngines() {}

    public static DefaultStatutoryReturnSlotEngine defaultDefaultStatutoryReturnSlotEngine() {
        return new DefaultStatutoryReturnSlotEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultStatutoryReturnSlotAdjuster(
                                new ArrayList<>(List.of(1914.0, 1961.0, 9910.0)),
                                new ArrayList<>(List.of(0.89, 0.87, 0.84))),
                        new CapDefaultStatutoryReturnSlotAdjuster(36999.0),
                        new LabelDefaultStatutoryReturnSlotAdjuster(
                                new HashMap<>(Map.of("online", 1.03, "south", 1.0, "west", 1.02))),
                        new RoundingDefaultStatutoryReturnSlotAdjuster(1.0),
                        new DefaultStatutoryReturnSlotThresholdOffsetAdjuster(1.54),
                        new PercentDefaultStatutoryReturnSlotAdjuster(7.2))),
                new ArrayList<>(),
                1.9,
                38052.7);
    }
}
