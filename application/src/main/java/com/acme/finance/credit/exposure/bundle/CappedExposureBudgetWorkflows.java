package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedExposureBudgetWorkflows {
    private CappedExposureBudgetWorkflows() {}

    public static CappedExposureBudgetManager newCappedExposureBudgetManager(CappedExposureBudgetStore store, Clock clock) {
        return new CappedExposureBudgetManager(
                store,
                CappedExposureBudgetRules.defaultCappedExposureBudgetValidator(),
                clock,
                new ArrayList<>());
    }
}
