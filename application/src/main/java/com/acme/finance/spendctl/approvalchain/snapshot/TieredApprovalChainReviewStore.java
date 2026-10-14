package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps tiered approval chain reviews by code. */
public interface TieredApprovalChainReviewStore {
    Optional<TieredApprovalChainReview> find(String code);

    void save(TieredApprovalChainReview item);

    boolean remove(String code);

    List<TieredApprovalChainReview> list();
}
