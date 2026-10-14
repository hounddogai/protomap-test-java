package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionProfileWorkflows {
    private CashPositionProfileWorkflows() {}

    public static CashPositionProfileService newCashPositionProfileService(CashPositionProfileStore store, Clock clock, Registry flags) {
        return new CashPositionProfileService(
                store,
                CashPositionProfileRules.defaultCashPositionProfileValidator(),
                clock,
                new ArrayList<>(),
                CashPositionProfileEngines.defaultCashPositionProfileEngine(flags));
    }
}
