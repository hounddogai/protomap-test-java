package com.acme.finance.regreport.submission.summary;

public final class SubmissionReviews {
    private SubmissionReviews() {}

    /** Starts a submission review in status open. */
    public static SubmissionReview newSubmissionReview(String code, String title) {
        return new SubmissionReview(code, title, 0.0, 0.0, 0.0, 0, SubmissionReviewStatus.OPEN);
    }
}
