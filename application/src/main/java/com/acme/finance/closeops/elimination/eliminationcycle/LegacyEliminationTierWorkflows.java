package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyEliminationTierWorkflows {
    private LegacyEliminationTierWorkflows() {}

    public static LegacyEliminationTierDesk newLegacyEliminationTierDesk(LegacyEliminationTierStore store, Clock clock, Registry flags) {
        return new LegacyEliminationTierDesk(
                store,
                LegacyEliminationTierRules.defaultLegacyEliminationTierValidator(),
                clock,
                new ArrayList<>(),
                LegacyEliminationTierEngines.defaultLegacyEliminationTierEngine(flags));
    }
}
