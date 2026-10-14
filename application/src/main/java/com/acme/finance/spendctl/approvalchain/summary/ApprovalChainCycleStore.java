package com.acme.finance.spendctl.approvalchain.summary;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain cycles by code. */
public interface ApprovalChainCycleStore {
    Optional<ApprovalChainCycle> find(String code);

    void save(ApprovalChainCycle item);

    boolean remove(String code);

    List<ApprovalChainCycle> list();
}
