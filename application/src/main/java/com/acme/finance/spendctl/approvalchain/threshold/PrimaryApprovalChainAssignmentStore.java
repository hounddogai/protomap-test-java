package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps primary approval chain assignments by code. */
public interface PrimaryApprovalChainAssignmentStore {
    Optional<PrimaryApprovalChainAssignment> find(String code);

    void save(PrimaryApprovalChainAssignment item);

    boolean remove(String code);

    List<PrimaryApprovalChainAssignment> list();
}
