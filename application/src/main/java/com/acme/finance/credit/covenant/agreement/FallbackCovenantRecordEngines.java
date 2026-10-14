package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCovenantRecordEngines {
    private FallbackCovenantRecordEngines() {}

    public static FallbackCovenantRecordEngine defaultFallbackCovenantRecordEngine() {
        return new FallbackCovenantRecordEngine(
                new ArrayList<>(List.of(
                        new ChannelFallbackCovenantRecordAdjuster(new HashMap<>(Map.of("central", 1.38, "north", 0.88))),
                        new CapFallbackCovenantRecordAdjuster(13181.0),
                        new TieredFallbackCovenantRecordAdjuster(
                                new ArrayList<>(List.of(3875.0, 4325.0, 5273.0, 9681.0)),
                                new ArrayList<>(List.of(1.18, 1.2, 0.88, 1.16))),
                        new PercentFallbackCovenantRecordAdjuster(-0.3))),
                new ArrayList<>(),
                1.7,
                96012.5);
    }
}
