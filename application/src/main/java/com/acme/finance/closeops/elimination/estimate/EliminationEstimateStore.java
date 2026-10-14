package com.acme.finance.closeops.elimination.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps elimination estimates by code. */
public interface EliminationEstimateStore {
    Optional<EliminationEstimate> find(String code);

    void save(EliminationEstimate item);

    boolean remove(String code);

    List<EliminationEstimate> list();
}
