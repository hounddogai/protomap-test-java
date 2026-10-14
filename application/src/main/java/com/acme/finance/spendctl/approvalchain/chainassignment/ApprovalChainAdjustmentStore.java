package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain adjustments by code. */
public interface ApprovalChainAdjustmentStore {
    Optional<ApprovalChainAdjustment> find(String code);

    void save(ApprovalChainAdjustment item);

    boolean remove(String code);

    List<ApprovalChainAdjustment> list();
}
