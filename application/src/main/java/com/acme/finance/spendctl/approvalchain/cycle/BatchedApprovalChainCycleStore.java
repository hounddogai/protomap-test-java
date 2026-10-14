package com.acme.finance.spendctl.approvalchain.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps batched approval chain cycles by code. */
public interface BatchedApprovalChainCycleStore {
    Optional<BatchedApprovalChainCycle> find(String code);

    void save(BatchedApprovalChainCycle item);

    boolean remove(String code);

    List<BatchedApprovalChainCycle> list();
}
