package com.acme.finance.credit.covenant.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyCovenantRecordEngines {
    private LegacyCovenantRecordEngines() {}

    public static LegacyCovenantRecordEngine defaultLegacyCovenantRecordEngine(Registry flags) {
        return new LegacyCovenantRecordEngine(
                new ArrayList<>(List.of(
                        new TitleLegacyCovenantRecordAdjuster(new HashMap<>(Map.of("west", 1.23))),
                        new TieredLegacyCovenantRecordAdjuster(
                                new ArrayList<>(List.of(4673.0, 9476.0)),
                                new ArrayList<>(List.of(1.01, 1.05))),
                        new PercentLegacyCovenantRecordAdjuster(5.4),
                        new FlaggedLegacyCovenantRecordAdjuster(flags, "legacy-covenant-record-regional", -9.3))),
                new ArrayList<>(),
                0.7,
                39618.1);
    }
}
