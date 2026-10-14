package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionCheckpointWorkflows {
    private CashPositionCheckpointWorkflows() {}

    public static CashPositionCheckpointDesk newCashPositionCheckpointDesk(CashPositionCheckpointStore store, Clock clock) {
        return new CashPositionCheckpointDesk(
                store,
                CashPositionCheckpointRules.defaultCashPositionCheckpointValidator(),
                clock,
                new ArrayList<>());
    }
}
