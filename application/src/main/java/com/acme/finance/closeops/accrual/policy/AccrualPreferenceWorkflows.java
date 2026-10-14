package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualPreferenceWorkflows {
    private AccrualPreferenceWorkflows() {}

    public static AccrualPreferenceManager newAccrualPreferenceManager(AccrualPreferenceStore store, Clock clock) {
        return new AccrualPreferenceManager(
                store,
                AccrualPreferenceRules.defaultAccrualPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
