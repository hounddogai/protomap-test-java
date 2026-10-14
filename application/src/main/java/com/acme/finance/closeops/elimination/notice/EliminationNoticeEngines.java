package com.acme.finance.closeops.elimination.notice;

import java.util.ArrayList;
import java.util.List;

public final class EliminationNoticeEngines {
    private EliminationNoticeEngines() {}

    public static EliminationNoticeEngine defaultEliminationNoticeEngine() {
        return new EliminationNoticeEngine(
                new ArrayList<>(List.of(
                        new TieredEliminationNoticeAdjuster(
                                new ArrayList<>(List.of(669.0, 6261.0, 8187.0, 9113.0)),
                                new ArrayList<>(List.of(0.93, 0.89, 0.83, 1.17))),
                        new EliminationNoticeAmountOffsetAdjuster(0.87),
                        new RoundingEliminationNoticeAdjuster(0.25))),
                new ArrayList<>(),
                2.7,
                11782.9);
    }
}
