package com.acme.finance.closeops.periodclose.allocation;

public final class PeriodCloseProfiles {
    private PeriodCloseProfiles() {}

    /** Starts a period close profile in status open. */
    public static PeriodCloseProfile newPeriodCloseProfile(String code, String title) {
        return new PeriodCloseProfile(
                code,
                title,
                "",
                false,
                0.0,
                0,
                0,
                "",
                0.0,
                false,
                "",
                PeriodCloseProfileStatus.OPEN);
    }
}
