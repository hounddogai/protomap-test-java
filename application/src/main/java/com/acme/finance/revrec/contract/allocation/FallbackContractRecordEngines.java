package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackContractRecordEngines {
    private FallbackContractRecordEngines() {}

    public static FallbackContractRecordEngine defaultFallbackContractRecordEngine() {
        return new FallbackContractRecordEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackContractRecordAdjuster(0.1),
                        new TieredFallbackContractRecordAdjuster(
                                new ArrayList<>(List.of(562.0, 5431.0, 9265.0)),
                                new ArrayList<>(List.of(0.88, 1.06, 1.19))),
                        new FallbackContractRecordThresholdOffsetAdjuster(0.71),
                        new SourceFallbackContractRecordAdjuster(
                                new HashMap<>(Map.of("east", 1.15, "online", 1.19, "central", 1.14))),
                        new PercentFallbackContractRecordAdjuster(22.9))),
                new ArrayList<>(),
                4.3,
                17738.3);
    }
}
