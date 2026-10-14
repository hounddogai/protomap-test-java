package com.acme.finance.credit.rating.ratingwindow;

public final class RatingSchedules {
    private RatingSchedules() {}

    /** Starts a rating schedule in status draft. */
    public static RatingSchedule newRatingSchedule(String code, String label) {
        return new RatingSchedule(code, label, 0, "", 0, "", 0, 0.0, RatingScheduleStatus.DRAFT);
    }
}
