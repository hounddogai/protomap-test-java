package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain overrides by code. */
public interface ApprovalChainOverrideStore {
    Optional<ApprovalChainOverride> find(String code);

    void save(ApprovalChainOverride item);

    boolean remove(String code);

    List<ApprovalChainOverride> list();
}
