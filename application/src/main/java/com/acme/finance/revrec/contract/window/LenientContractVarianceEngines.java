package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientContractVarianceEngines {
    private LenientContractVarianceEngines() {}

    public static LenientContractVarianceEngine defaultLenientContractVarianceEngine() {
        return new LenientContractVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientContractVarianceAdjuster(17.8),
                        new TieredLenientContractVarianceAdjuster(
                                new ArrayList<>(List.of(1004.0, 2173.0, 5143.0, 9446.0)),
                                new ArrayList<>(List.of(1.18, 0.82, 1.08, 0.95))),
                        new LenientContractVarianceVersionOffsetAdjuster(0.59),
                        new RoundingLenientContractVarianceAdjuster(0.1),
                        new PercentLenientContractVarianceAdjuster(1.1),
                        new TitleLenientContractVarianceAdjuster(
                                new HashMap<>(Map.of("east", 1.22, "west", 0.73, "south", 1.1))))),
                new ArrayList<>(),
                3.6,
                75244.3);
    }
}
