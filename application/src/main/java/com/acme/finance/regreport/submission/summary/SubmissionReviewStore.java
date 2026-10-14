package com.acme.finance.regreport.submission.summary;

import java.util.List;
import java.util.Optional;

/** Keeps submission reviews by code. */
public interface SubmissionReviewStore {
    Optional<SubmissionReview> find(String code);

    void save(SubmissionReview item);

    boolean remove(String code);

    List<SubmissionReview> list();
}
