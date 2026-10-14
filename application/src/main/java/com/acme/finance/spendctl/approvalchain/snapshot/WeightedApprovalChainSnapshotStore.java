package com.acme.finance.spendctl.approvalchain.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps weighted approval chain snapshots by code. */
public interface WeightedApprovalChainSnapshotStore {
    Optional<WeightedApprovalChainSnapshot> find(String code);

    void save(WeightedApprovalChainSnapshot item);

    boolean remove(String code);

    List<WeightedApprovalChainSnapshot> list();
}
