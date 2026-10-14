package com.acme.finance.investor.commitment.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps commitment profiles by code. */
public interface CommitmentProfileStore {
    Optional<CommitmentProfile> find(String code);

    void save(CommitmentProfile item);

    boolean remove(String code);

    List<CommitmentProfile> list();
}
