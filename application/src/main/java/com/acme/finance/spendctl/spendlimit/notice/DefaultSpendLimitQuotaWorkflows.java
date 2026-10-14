package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultSpendLimitQuotaWorkflows {
    private DefaultSpendLimitQuotaWorkflows() {}

    public static DefaultSpendLimitQuotaService newDefaultSpendLimitQuotaService(DefaultSpendLimitQuotaStore store, Clock clock) {
        return new DefaultSpendLimitQuotaService(
                store,
                DefaultSpendLimitQuotaRules.defaultDefaultSpendLimitQuotaValidator(),
                clock,
                new ArrayList<>());
    }
}
