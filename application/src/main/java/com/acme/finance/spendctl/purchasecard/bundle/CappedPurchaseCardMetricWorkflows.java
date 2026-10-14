package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedPurchaseCardMetricWorkflows {
    private CappedPurchaseCardMetricWorkflows() {}

    public static CappedPurchaseCardMetricWorkflow newCappedPurchaseCardMetricWorkflow(CappedPurchaseCardMetricStore store, Clock clock) {
        return new CappedPurchaseCardMetricWorkflow(
                store,
                CappedPurchaseCardMetricRules.defaultCappedPurchaseCardMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
