package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain assignments by code. */
public interface ApprovalChainAssignmentStore {
    Optional<ApprovalChainAssignment> find(String code);

    void save(ApprovalChainAssignment item);

    boolean remove(String code);

    List<ApprovalChainAssignment> list();
}
