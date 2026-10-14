package com.acme.finance.closeops.elimination.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps elimination scores by code. */
public interface EliminationScoreStore {
    Optional<EliminationScore> find(String code);

    void save(EliminationScore item);

    boolean remove(String code);

    List<EliminationScore> list();
}
