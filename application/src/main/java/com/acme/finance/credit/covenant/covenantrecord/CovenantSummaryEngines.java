package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CovenantSummaryEngines {
    private CovenantSummaryEngines() {}

    public static CovenantSummaryEngine defaultCovenantSummaryEngine(Registry flags) {
        return new CovenantSummaryEngine(
                new ArrayList<>(List.of(
                        new CapCovenantSummaryAdjuster(41127.0),
                        new MinimumCovenantSummaryAdjuster(19.4),
                        new FlaggedCovenantSummaryAdjuster(flags, "covenant-summary-scheduled", 1.7),
                        new PercentCovenantSummaryAdjuster(22.3),
                        new CovenantSummaryScoreOffsetAdjuster(0.19),
                        new TieredCovenantSummaryAdjuster(
                                new ArrayList<>(List.of(752.0, 1637.0, 2711.0, 9173.0)),
                                new ArrayList<>(List.of(1.15, 0.8, 1.11, 1.2))))),
                new ArrayList<>(),
                4.6,
                61557.0);
    }
}
