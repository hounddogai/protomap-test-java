package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation requests by code. */
public interface ReconciliationRequestStore {
    Optional<ReconciliationRequest> find(String code);

    void save(ReconciliationRequest item);

    boolean remove(String code);

    List<ReconciliationRequest> list();
}
