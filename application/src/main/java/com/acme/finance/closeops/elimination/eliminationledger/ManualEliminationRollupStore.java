package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;
import java.util.Optional;

/** Keeps manual elimination rollups by code. */
public interface ManualEliminationRollupStore {
    Optional<ManualEliminationRollup> find(String code);

    void save(ManualEliminationRollup item);

    boolean remove(String code);

    List<ManualEliminationRollup> list();
}
