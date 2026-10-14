package com.acme.finance.spendctl.approvalchain.variance;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain targets by code. */
public interface ApprovalChainTargetStore {
    Optional<ApprovalChainTarget> find(String code);

    void save(ApprovalChainTarget item);

    boolean remove(String code);

    List<ApprovalChainTarget> list();
}
