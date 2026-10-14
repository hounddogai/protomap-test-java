package com.acme.finance.regreport.validation.template;

import java.util.List;
import java.util.Optional;

/** Keeps batched validation reviews by code. */
public interface BatchedValidationReviewStore {
    Optional<BatchedValidationReview> find(String code);

    void save(BatchedValidationReview item);

    boolean remove(String code);

    List<BatchedValidationReview> list();
}
