package com.acme.finance.closeops.reconciliation.rule;

import java.util.HashMap;

public final class SeasonalReconciliationOverrides {
    private SeasonalReconciliationOverrides() {}

    /** Starts a seasonal reconciliation override in status idle. */
    public static SeasonalReconciliationOverride newSeasonalReconciliationOverride(String code, String label) {
        return new SeasonalReconciliationOverride(
                code,
                label,
                false,
                0,
                "",
                new HashMap<>(),
                SeasonalReconciliationOverrideStatus.IDLE);
    }
}
