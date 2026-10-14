package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultSpendLimitClaimWorkflows {
    private DefaultSpendLimitClaimWorkflows() {}

    public static DefaultSpendLimitClaimService newDefaultSpendLimitClaimService(DefaultSpendLimitClaimStore store, Clock clock) {
        return new DefaultSpendLimitClaimService(
                store,
                DefaultSpendLimitClaimRules.defaultDefaultSpendLimitClaimValidator(),
                clock,
                new ArrayList<>(),
                DefaultSpendLimitClaimEngines.defaultDefaultSpendLimitClaimEngine());
    }
}
