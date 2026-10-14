package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;
import java.util.Optional;

/** Keeps batched approval chain assignments by code. */
public interface BatchedApprovalChainAssignmentStore {
    Optional<BatchedApprovalChainAssignment> find(String code);

    void save(BatchedApprovalChainAssignment item);

    boolean remove(String code);

    List<BatchedApprovalChainAssignment> list();
}
