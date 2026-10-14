package com.acme.finance.closeops.consolidation.request;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation exceptions by code. */
public interface ConsolidationExceptionStore {
    Optional<ConsolidationException> find(String code);

    void save(ConsolidationException item);

    boolean remove(String code);

    List<ConsolidationException> list();
}
