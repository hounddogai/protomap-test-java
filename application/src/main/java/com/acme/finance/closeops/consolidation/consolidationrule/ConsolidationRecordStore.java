package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation records by code. */
public interface ConsolidationRecordStore {
    Optional<ConsolidationRecord> find(String code);

    void save(ConsolidationRecord item);

    boolean remove(String code);

    List<ConsolidationRecord> list();
}
