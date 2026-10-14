package com.acme.finance.revrec.contract.review;

import java.util.List;
import java.util.Optional;

/** Keeps contract reviews by code. */
public interface ContractReviewStore {
    Optional<ContractReview> find(String code);

    void save(ContractReview item);

    boolean remove(String code);

    List<ContractReview> list();
}
