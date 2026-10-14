package com.acme.finance.spendctl.approvalchain.review;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain reviews by code. */
public interface ApprovalChainReviewStore {
    Optional<ApprovalChainReview> find(String code);

    void save(ApprovalChainReview item);

    boolean remove(String code);

    List<ApprovalChainReview> list();
}
