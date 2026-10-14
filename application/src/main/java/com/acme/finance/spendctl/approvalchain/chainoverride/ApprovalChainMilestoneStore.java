package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain milestones by code. */
public interface ApprovalChainMilestoneStore {
    Optional<ApprovalChainMilestone> find(String code);

    void save(ApprovalChainMilestone item);

    boolean remove(String code);

    List<ApprovalChainMilestone> list();
}
