package com.acme.finance.closeops.elimination.entry;

import java.util.List;
import java.util.Optional;

/** Keeps elimination adjustments by code. */
public interface EliminationAdjustmentStore {
    Optional<EliminationAdjustment> find(String code);

    void save(EliminationAdjustment item);

    boolean remove(String code);

    List<EliminationAdjustment> list();
}
