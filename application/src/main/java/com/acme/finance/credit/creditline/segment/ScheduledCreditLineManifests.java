package com.acme.finance.credit.creditline.segment;

public final class ScheduledCreditLineManifests {
    private ScheduledCreditLineManifests() {}

    /** Starts a scheduled credit line manifest in status planned. */
    public static ScheduledCreditLineManifest newScheduledCreditLineManifest(String code, String label) {
        return new ScheduledCreditLineManifest(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                0.0,
                0,
                "",
                ScheduledCreditLineManifestStatus.PLANNED);
    }
}
