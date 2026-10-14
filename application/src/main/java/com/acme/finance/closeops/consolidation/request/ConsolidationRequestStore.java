package com.acme.finance.closeops.consolidation.request;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation requests by code. */
public interface ConsolidationRequestStore {
    Optional<ConsolidationRequest> find(String code);

    void save(ConsolidationRequest item);

    boolean remove(String code);

    List<ConsolidationRequest> list();
}
