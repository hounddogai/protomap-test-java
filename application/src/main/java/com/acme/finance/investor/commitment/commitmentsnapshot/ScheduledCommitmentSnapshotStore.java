package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled commitment snapshots by code. */
public interface ScheduledCommitmentSnapshotStore {
    Optional<ScheduledCommitmentSnapshot> find(String code);

    void save(ScheduledCommitmentSnapshot item);

    boolean remove(String code);

    List<ScheduledCommitmentSnapshot> list();
}
