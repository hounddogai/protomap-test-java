package com.acme.finance.investor.commitment.target;

import java.util.List;
import java.util.Optional;

/** Keeps commitment targets by code. */
public interface CommitmentTargetStore {
    Optional<CommitmentTarget> find(String code);

    void save(CommitmentTarget item);

    boolean remove(String code);

    List<CommitmentTarget> list();
}
