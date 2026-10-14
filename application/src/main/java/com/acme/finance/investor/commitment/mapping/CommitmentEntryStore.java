package com.acme.finance.investor.commitment.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps commitment entries by code. */
public interface CommitmentEntryStore {
    Optional<CommitmentEntry> find(String code);

    void save(CommitmentEntry item);

    boolean remove(String code);

    List<CommitmentEntry> list();
}
