package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class EliminationDraftEngines {
    private EliminationDraftEngines() {}

    public static EliminationDraftEngine defaultEliminationDraftEngine(Registry flags) {
        return new EliminationDraftEngine(
                new ArrayList<>(List.of(
                        new CapEliminationDraftAdjuster(35525.0),
                        new PercentEliminationDraftAdjuster(-23.4),
                        new LocaleEliminationDraftAdjuster(new HashMap<>(Map.of("north", 1.07, "east", 1.34, "online", 1.37))),
                        new MinimumEliminationDraftAdjuster(36.5),
                        new RoundingEliminationDraftAdjuster(0.05),
                        new FlaggedEliminationDraftAdjuster(flags, "elimination-draft-regional", 6.3))),
                new ArrayList<>(),
                4.8,
                5336.6);
    }
}
