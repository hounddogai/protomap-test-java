package com.acme.finance.closeops.elimination.variance;

import java.util.List;
import java.util.Optional;

/** Keeps global elimination scores by code. */
public interface GlobalEliminationScoreStore {
    Optional<GlobalEliminationScore> find(String code);

    void save(GlobalEliminationScore item);

    boolean remove(String code);

    List<GlobalEliminationScore> list();
}
