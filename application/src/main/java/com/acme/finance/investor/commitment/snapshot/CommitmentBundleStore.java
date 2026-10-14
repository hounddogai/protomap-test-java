package com.acme.finance.investor.commitment.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps commitment bundles by code. */
public interface CommitmentBundleStore {
    Optional<CommitmentBundle> find(String code);

    void save(CommitmentBundle item);

    boolean remove(String code);

    List<CommitmentBundle> list();
}
