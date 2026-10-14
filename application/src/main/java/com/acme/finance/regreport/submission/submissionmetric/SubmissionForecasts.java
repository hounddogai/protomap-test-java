package com.acme.finance.regreport.submission.submissionmetric;

public final class SubmissionForecasts {
    private SubmissionForecasts() {}

    /** Starts a submission forecast in status draft. */
    public static SubmissionForecast newSubmissionForecast(String code, String label) {
        return new SubmissionForecast(code, label, 0, 0, "", 0, "", 0.0, SubmissionForecastStatus.DRAFT);
    }
}
