package com.acme.finance.investor.commitment.audit;

import java.util.List;
import java.util.Optional;

/** Keeps commitment claims by code. */
public interface CommitmentClaimStore {
    Optional<CommitmentClaim> find(String code);

    void save(CommitmentClaim item);

    boolean remove(String code);

    List<CommitmentClaim> list();
}
