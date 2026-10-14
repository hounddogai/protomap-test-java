package com.acme.finance.leasing.paymentschedule.manifest;

public final class FallbackPaymentScheduleManifests {
    private FallbackPaymentScheduleManifests() {}

    /** Starts a fallback payment schedule manifest in status planned. */
    public static FallbackPaymentScheduleManifest newFallbackPaymentScheduleManifest(String code, String label) {
        return new FallbackPaymentScheduleManifest(
                code,
                label,
                0.0,
                0.0,
                "",
                FallbackPaymentScheduleManifestStatus.PLANNED);
    }
}
