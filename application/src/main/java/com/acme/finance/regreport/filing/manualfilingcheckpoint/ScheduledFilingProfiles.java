package com.acme.finance.regreport.filing.manualfilingcheckpoint;

public final class ScheduledFilingProfiles {
    private ScheduledFilingProfiles() {}

    /** Starts a scheduled filing profile in status planned. */
    public static ScheduledFilingProfile newScheduledFilingProfile(String code, String label) {
        return new ScheduledFilingProfile(
                code,
                label,
                false,
                "",
                "",
                "",
                0.0,
                0,
                "",
                ScheduledFilingProfileStatus.PLANNED);
    }
}
