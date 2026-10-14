package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimarySpendLimitQuotaWorkflows {
    private PrimarySpendLimitQuotaWorkflows() {}

    public static PrimarySpendLimitQuotaDesk newPrimarySpendLimitQuotaDesk(PrimarySpendLimitQuotaStore store, Clock clock, Registry flags) {
        return new PrimarySpendLimitQuotaDesk(
                store,
                PrimarySpendLimitQuotaRules.defaultPrimarySpendLimitQuotaValidator(),
                clock,
                new ArrayList<>(),
                PrimarySpendLimitQuotaEngines.defaultPrimarySpendLimitQuotaEngine(flags));
    }
}
