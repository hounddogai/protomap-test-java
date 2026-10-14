package com.acme.finance.investor.commitment.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps commitment records by code. */
public interface CommitmentRecordStore {
    Optional<CommitmentRecord> find(String code);

    void save(CommitmentRecord item);

    boolean remove(String code);

    List<CommitmentRecord> list();
}
