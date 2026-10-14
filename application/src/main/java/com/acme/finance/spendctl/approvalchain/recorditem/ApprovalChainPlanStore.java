package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain plans by code. */
public interface ApprovalChainPlanStore {
    Optional<ApprovalChainPlan> find(String code);

    void save(ApprovalChainPlan item);

    boolean remove(String code);

    List<ApprovalChainPlan> list();
}
