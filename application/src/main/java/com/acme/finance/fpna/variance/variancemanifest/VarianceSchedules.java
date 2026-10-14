package com.acme.finance.fpna.variance.variancemanifest;

public final class VarianceSchedules {
    private VarianceSchedules() {}

    /** Starts a variance schedule in status draft. */
    public static VarianceSchedule newVarianceSchedule(String code, String title) {
        return new VarianceSchedule(code, title, "", 0.0, 0.0, "", 0, VarianceScheduleStatus.DRAFT);
    }
}
