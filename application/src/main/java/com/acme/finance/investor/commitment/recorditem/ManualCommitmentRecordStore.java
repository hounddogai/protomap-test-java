package com.acme.finance.investor.commitment.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps manual commitment records by code. */
public interface ManualCommitmentRecordStore {
    Optional<ManualCommitmentRecord> find(String code);

    void save(ManualCommitmentRecord item);

    boolean remove(String code);

    List<ManualCommitmentRecord> list();
}
