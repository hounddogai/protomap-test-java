package com.acme.finance.investor.commitment.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps pending commitment snapshots by code. */
public interface PendingCommitmentSnapshotStore {
    Optional<PendingCommitmentSnapshot> find(String code);

    void save(PendingCommitmentSnapshot item);

    boolean remove(String code);

    List<PendingCommitmentSnapshot> list();
}
