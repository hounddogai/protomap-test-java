package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;

public final class AdaptiveAccrualEntries {
    private AdaptiveAccrualEntries() {}

    /** Starts a adaptive accrual entry in status planned. */
    public static AdaptiveAccrualEntry newAdaptiveAccrualEntry(String code, String label) {
        return new AdaptiveAccrualEntry(
                code,
                label,
                "",
                "",
                0,
                0.0,
                "",
                0.0,
                0,
                new ArrayList<>(),
                "",
                AdaptiveAccrualEntryStatus.PLANNED);
    }
}
