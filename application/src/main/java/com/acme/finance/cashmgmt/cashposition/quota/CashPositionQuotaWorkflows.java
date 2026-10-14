package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CashPositionQuotaWorkflows {
    private CashPositionQuotaWorkflows() {}

    public static CashPositionQuotaWorkflow newCashPositionQuotaWorkflow(CashPositionQuotaStore store, Clock clock) {
        return new CashPositionQuotaWorkflow(
                store,
                CashPositionQuotaRules.defaultCashPositionQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
