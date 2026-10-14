package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation exceptions by code. */
public interface ReconciliationExceptionStore {
    Optional<ReconciliationException> find(String code);

    void save(ReconciliationException item);

    boolean remove(String code);

    List<ReconciliationException> list();
}
