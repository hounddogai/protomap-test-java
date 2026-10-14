package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientStandalonePriceSlotEngines {
    private LenientStandalonePriceSlotEngines() {}

    public static LenientStandalonePriceSlotEngine defaultLenientStandalonePriceSlotEngine() {
        return new LenientStandalonePriceSlotEngine(
                new ArrayList<>(List.of(
                        new TieredLenientStandalonePriceSlotAdjuster(
                                new ArrayList<>(List.of(3897.0, 5644.0)),
                                new ArrayList<>(List.of(1.11, 0.88))),
                        new LenientStandalonePriceSlotMaximumOffsetAdjuster(1.49),
                        new PercentLenientStandalonePriceSlotAdjuster(-16.8),
                        new CapLenientStandalonePriceSlotAdjuster(20951.0),
                        new RegionLenientStandalonePriceSlotAdjuster(
                                new HashMap<>(Map.of("central", 0.91, "online", 0.93, "north", 1.2))))),
                new ArrayList<>(),
                1.2,
                26157.3);
    }
}
