package com.acme.finance.closeops.elimination.draft;

import java.util.List;
import java.util.Optional;

/** Keeps elimination records by code. */
public interface EliminationRecordStore {
    Optional<EliminationRecord> find(String code);

    void save(EliminationRecord item);

    boolean remove(String code);

    List<EliminationRecord> list();
}
