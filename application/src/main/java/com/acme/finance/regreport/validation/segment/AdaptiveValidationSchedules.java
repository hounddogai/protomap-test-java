package com.acme.finance.regreport.validation.segment;

public final class AdaptiveValidationSchedules {
    private AdaptiveValidationSchedules() {}

    /** Starts a adaptive validation schedule in status planned. */
    public static AdaptiveValidationSchedule newAdaptiveValidationSchedule(String code, String label) {
        return new AdaptiveValidationSchedule(
                code,
                label,
                "",
                "",
                0,
                0.0,
                0.0,
                0.0,
                0.0,
                AdaptiveValidationScheduleStatus.PLANNED);
    }
}
