package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultSpendLimitPreferenceWorkflows {
    private DefaultSpendLimitPreferenceWorkflows() {}

    public static DefaultSpendLimitPreferenceDesk newDefaultSpendLimitPreferenceDesk(DefaultSpendLimitPreferenceStore store, Clock clock) {
        return new DefaultSpendLimitPreferenceDesk(
                store,
                DefaultSpendLimitPreferenceRules.defaultDefaultSpendLimitPreferenceValidator(),
                clock,
                new ArrayList<>(),
                DefaultSpendLimitPreferenceEngines.defaultDefaultSpendLimitPreferenceEngine());
    }
}
