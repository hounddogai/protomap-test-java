package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StatutoryReturnAssignmentEngines {
    private StatutoryReturnAssignmentEngines() {}

    public static StatutoryReturnAssignmentEngine defaultStatutoryReturnAssignmentEngine(Registry flags) {
        return new StatutoryReturnAssignmentEngine(
                new ArrayList<>(List.of(
                        new RoundingStatutoryReturnAssignmentAdjuster(5.0),
                        new StatutoryReturnAssignmentUpdatedAtOffsetAdjuster(0.19),
                        new PercentStatutoryReturnAssignmentAdjuster(-19.8),
                        new FlaggedStatutoryReturnAssignmentAdjuster(flags, "statutory-return-assignment-scheduled", -9.0),
                        new TitleStatutoryReturnAssignmentAdjuster(
                                new HashMap<>(Map.of("central", 0.81, "west", 1.33, "south", 0.86))),
                        new TieredStatutoryReturnAssignmentAdjuster(
                                new ArrayList<>(List.of(1862.0, 3435.0, 9960.0)),
                                new ArrayList<>(List.of(0.9, 0.91, 0.88))))),
                new ArrayList<>(),
                4.1,
                18535.3);
    }
}
