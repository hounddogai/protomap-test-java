package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedCashPositionDraftWorkflows {
    private WeightedCashPositionDraftWorkflows() {}

    public static WeightedCashPositionDraftDesk newWeightedCashPositionDraftDesk(WeightedCashPositionDraftStore store, Clock clock) {
        return new WeightedCashPositionDraftDesk(
                store,
                WeightedCashPositionDraftRules.defaultWeightedCashPositionDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
