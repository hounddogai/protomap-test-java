package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionSegmentWorkflows {
    private CashPositionSegmentWorkflows() {}

    public static CashPositionSegmentManager newCashPositionSegmentManager(CashPositionSegmentStore store, Clock clock) {
        return new CashPositionSegmentManager(
                store,
                CashPositionSegmentRules.defaultCashPositionSegmentValidator(),
                clock,
                new ArrayList<>());
    }
}
