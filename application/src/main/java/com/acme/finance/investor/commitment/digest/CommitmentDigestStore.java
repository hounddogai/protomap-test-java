package com.acme.finance.investor.commitment.digest;

import java.util.List;
import java.util.Optional;

/** Keeps commitment digests by code. */
public interface CommitmentDigestStore {
    Optional<CommitmentDigest> find(String code);

    void save(CommitmentDigest item);

    boolean remove(String code);

    List<CommitmentDigest> list();
}
