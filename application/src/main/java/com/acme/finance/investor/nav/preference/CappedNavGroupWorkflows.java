package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CappedNavGroupWorkflows {
    private CappedNavGroupWorkflows() {}

    public static CappedNavGroupDesk newCappedNavGroupDesk(CappedNavGroupStore store, Clock clock, Registry flags) {
        return new CappedNavGroupDesk(
                store,
                CappedNavGroupRules.defaultCappedNavGroupValidator(),
                clock,
                new ArrayList<>(),
                CappedNavGroupEngines.defaultCappedNavGroupEngine(flags));
    }
}
