package com.acme.finance.closeops.accrual.accrualledger;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalAccrualAssignmentEngines {
    private SeasonalAccrualAssignmentEngines() {}

    public static SeasonalAccrualAssignmentEngine defaultSeasonalAccrualAssignmentEngine(Registry flags) {
        return new SeasonalAccrualAssignmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalAccrualAssignmentAdjuster(flags, "seasonal-accrual-assignment-weighted", 2.6),
                        new PercentSeasonalAccrualAssignmentAdjuster(24.4),
                        new RoundingSeasonalAccrualAssignmentAdjuster(1.0),
                        new TitleSeasonalAccrualAssignmentAdjuster(
                                new HashMap<>(Map.of("central", 1.29, "retail", 0.72, "north", 1.27))))),
                new ArrayList<>(),
                4.4,
                24867.5);
    }
}
