package com.acme.finance.spendctl.spendlimit.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SpendLimitPreferenceWorkflows {
    private SpendLimitPreferenceWorkflows() {}

    public static SpendLimitPreferenceService newSpendLimitPreferenceService(SpendLimitPreferenceStore store, Clock clock) {
        return new SpendLimitPreferenceService(
                store,
                SpendLimitPreferenceRules.defaultSpendLimitPreferenceValidator(),
                clock,
                new ArrayList<>(),
                SpendLimitPreferenceEngines.defaultSpendLimitPreferenceEngine());
    }
}
