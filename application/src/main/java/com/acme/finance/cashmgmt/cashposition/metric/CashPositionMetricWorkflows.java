package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionMetricWorkflows {
    private CashPositionMetricWorkflows() {}

    public static CashPositionMetricWorkflow newCashPositionMetricWorkflow(CashPositionMetricStore store, Clock clock) {
        return new CashPositionMetricWorkflow(
                store,
                CashPositionMetricRules.defaultCashPositionMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
