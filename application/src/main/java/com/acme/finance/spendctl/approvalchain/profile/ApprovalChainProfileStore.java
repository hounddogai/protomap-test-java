package com.acme.finance.spendctl.approvalchain.profile;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain profiles by code. */
public interface ApprovalChainProfileStore {
    Optional<ApprovalChainProfile> find(String code);

    void save(ApprovalChainProfile item);

    boolean remove(String code);

    List<ApprovalChainProfile> list();
}
