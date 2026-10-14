package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyAccrualPreferenceWorkflows {
    private LegacyAccrualPreferenceWorkflows() {}

    public static LegacyAccrualPreferenceService newLegacyAccrualPreferenceService(LegacyAccrualPreferenceStore store, Clock clock) {
        return new LegacyAccrualPreferenceService(
                store,
                LegacyAccrualPreferenceRules.defaultLegacyAccrualPreferenceValidator(),
                clock,
                new ArrayList<>());
    }
}
