package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionReviewWorkflows {
    private CashPositionReviewWorkflows() {}

    public static CashPositionReviewService newCashPositionReviewService(CashPositionReviewStore store, Clock clock) {
        return new CashPositionReviewService(
                store,
                CashPositionReviewRules.defaultCashPositionReviewValidator(),
                clock,
                new ArrayList<>());
    }
}
