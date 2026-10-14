package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps fallback reconciliation requests by code. */
public interface FallbackReconciliationRequestStore {
    Optional<FallbackReconciliationRequest> find(String code);

    void save(FallbackReconciliationRequest item);

    boolean remove(String code);

    List<FallbackReconciliationRequest> list();
}
