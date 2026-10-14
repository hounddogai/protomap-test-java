package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain estimates by code. */
public interface ApprovalChainEstimateStore {
    Optional<ApprovalChainEstimate> find(String code);

    void save(ApprovalChainEstimate item);

    boolean remove(String code);

    List<ApprovalChainEstimate> list();
}
