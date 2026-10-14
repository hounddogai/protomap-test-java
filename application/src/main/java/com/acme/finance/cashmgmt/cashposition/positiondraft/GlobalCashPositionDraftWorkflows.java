package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalCashPositionDraftWorkflows {
    private GlobalCashPositionDraftWorkflows() {}

    public static GlobalCashPositionDraftDesk newGlobalCashPositionDraftDesk(GlobalCashPositionDraftStore store, Clock clock) {
        return new GlobalCashPositionDraftDesk(
                store,
                GlobalCashPositionDraftRules.defaultGlobalCashPositionDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
