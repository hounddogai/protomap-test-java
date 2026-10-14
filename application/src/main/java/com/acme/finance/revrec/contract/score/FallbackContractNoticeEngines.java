package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public final class FallbackContractNoticeEngines {
    private FallbackContractNoticeEngines() {}

    public static FallbackContractNoticeEngine defaultFallbackContractNoticeEngine() {
        return new FallbackContractNoticeEngine(
                new ArrayList<>(List.of(
                        new FallbackContractNoticeEndsAtOffsetAdjuster(0.07),
                        new CapFallbackContractNoticeAdjuster(2297.0),
                        new RoundingFallbackContractNoticeAdjuster(0.1),
                        new TieredFallbackContractNoticeAdjuster(
                                new ArrayList<>(List.of(265.0, 3428.0)),
                                new ArrayList<>(List.of(1.2, 1.14))))),
                new ArrayList<>(),
                1.9,
                18618.0);
    }
}
