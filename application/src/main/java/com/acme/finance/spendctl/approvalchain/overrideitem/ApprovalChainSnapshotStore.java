package com.acme.finance.spendctl.approvalchain.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain snapshots by code. */
public interface ApprovalChainSnapshotStore {
    Optional<ApprovalChainSnapshot> find(String code);

    void save(ApprovalChainSnapshot item);

    boolean remove(String code);

    List<ApprovalChainSnapshot> list();
}
