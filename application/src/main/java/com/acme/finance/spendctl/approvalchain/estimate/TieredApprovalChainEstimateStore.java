package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps tiered approval chain estimates by code. */
public interface TieredApprovalChainEstimateStore {
    Optional<TieredApprovalChainEstimate> find(String code);

    void save(TieredApprovalChainEstimate item);

    boolean remove(String code);

    List<TieredApprovalChainEstimate> list();
}
