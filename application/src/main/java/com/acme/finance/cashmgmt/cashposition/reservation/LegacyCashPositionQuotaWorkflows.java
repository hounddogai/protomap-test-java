package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyCashPositionQuotaWorkflows {
    private LegacyCashPositionQuotaWorkflows() {}

    public static LegacyCashPositionQuotaDesk newLegacyCashPositionQuotaDesk(LegacyCashPositionQuotaStore store, Clock clock, Registry flags) {
        return new LegacyCashPositionQuotaDesk(
                store,
                LegacyCashPositionQuotaRules.defaultLegacyCashPositionQuotaValidator(),
                clock,
                new ArrayList<>(),
                LegacyCashPositionQuotaEngines.defaultLegacyCashPositionQuotaEngine(flags));
    }
}
