package com.acme.finance.regreport.filing.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps filing reviews by code. */
public interface FilingReviewStore {
    Optional<FilingReview> find(String code);

    void save(FilingReview item);

    boolean remove(String code);

    List<FilingReview> list();
}
