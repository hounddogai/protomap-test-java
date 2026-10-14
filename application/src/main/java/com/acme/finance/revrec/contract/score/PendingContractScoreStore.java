package com.acme.finance.revrec.contract.score;

import java.util.List;
import java.util.Optional;

/** Keeps pending contract scores by code. */
public interface PendingContractScoreStore {
    Optional<PendingContractScore> find(String code);

    void save(PendingContractScore item);

    boolean remove(String code);

    List<PendingContractScore> list();
}
