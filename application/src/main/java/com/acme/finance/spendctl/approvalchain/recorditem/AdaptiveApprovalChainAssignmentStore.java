package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive approval chain assignments by code. */
public interface AdaptiveApprovalChainAssignmentStore {
    Optional<AdaptiveApprovalChainAssignment> find(String code);

    void save(AdaptiveApprovalChainAssignment item);

    boolean remove(String code);

    List<AdaptiveApprovalChainAssignment> list();
}
