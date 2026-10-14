package com.acme.finance.investor.commitment.score;

import java.util.List;
import java.util.Optional;

/** Keeps commitment scores by code. */
public interface CommitmentScoreStore {
    Optional<CommitmentScore> find(String code);

    void save(CommitmentScore item);

    boolean remove(String code);

    List<CommitmentScore> list();
}
