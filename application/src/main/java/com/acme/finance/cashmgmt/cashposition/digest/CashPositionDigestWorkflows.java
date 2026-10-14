package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CashPositionDigestWorkflows {
    private CashPositionDigestWorkflows() {}

    public static CashPositionDigestDesk newCashPositionDigestDesk(CashPositionDigestStore store, Clock clock, Registry flags) {
        return new CashPositionDigestDesk(
                store,
                CashPositionDigestRules.defaultCashPositionDigestValidator(),
                clock,
                new ArrayList<>(),
                CashPositionDigestEngines.defaultCashPositionDigestEngine(flags));
    }
}
