package com.acme.finance.investor.commitment.digest;

import java.util.List;
import java.util.Optional;

/** Keeps commitment variances by code. */
public interface CommitmentVarianceStore {
    Optional<CommitmentVariance> find(String code);

    void save(CommitmentVariance item);

    boolean remove(String code);

    List<CommitmentVariance> list();
}
