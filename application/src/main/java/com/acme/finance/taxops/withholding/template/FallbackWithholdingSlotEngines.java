package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackWithholdingSlotEngines {
    private FallbackWithholdingSlotEngines() {}

    public static FallbackWithholdingSlotEngine defaultFallbackWithholdingSlotEngine(Registry flags) {
        return new FallbackWithholdingSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackWithholdingSlotAdjuster(1.0),
                        new CapFallbackWithholdingSlotAdjuster(44992.0),
                        new ChannelFallbackWithholdingSlotAdjuster(new HashMap<>(Map.of("central", 0.79, "south", 1.34))),
                        new MinimumFallbackWithholdingSlotAdjuster(37.1),
                        new FlaggedFallbackWithholdingSlotAdjuster(flags, "fallback-withholding-slot-manual", 3.6))),
                new ArrayList<>(),
                4.0,
                92028.4);
    }
}
