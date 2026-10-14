package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientCashPositionScoreEngines {
    private LenientCashPositionScoreEngines() {}

    public static LenientCashPositionScoreEngine defaultLenientCashPositionScoreEngine(Registry flags) {
        return new LenientCashPositionScoreEngine(
                new ArrayList<>(List.of(
                        new TieredLenientCashPositionScoreAdjuster(
                                new ArrayList<>(List.of(410.0, 4970.0)),
                                new ArrayList<>(List.of(0.82, 1.09))),
                        new FlaggedLenientCashPositionScoreAdjuster(flags, "lenient-cash-position-score-lenient", -8.4),
                        new LenientCashPositionScoreRateOffsetAdjuster(0.39))),
                new ArrayList<>(),
                2.5,
                45906.0);
    }
}
