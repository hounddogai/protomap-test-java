package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation scores by code. */
public interface ReconciliationScoreStore {
    Optional<ReconciliationScore> find(String code);

    void save(ReconciliationScore item);

    boolean remove(String code);

    List<ReconciliationScore> list();
}
