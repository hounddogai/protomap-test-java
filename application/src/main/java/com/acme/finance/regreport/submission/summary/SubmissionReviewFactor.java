package com.acme.finance.regreport.submission.summary;

/** One step of the submission review calculation. */
public interface SubmissionReviewFactor {
    String describe();

    double adjust(SubmissionReview item, double value);
}
