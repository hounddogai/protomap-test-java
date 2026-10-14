package com.acme.finance.closeops.consolidation.review;

import java.util.List;
import java.util.Optional;

/** Keeps tiered consolidation exceptions by code. */
public interface TieredConsolidationExceptionStore {
    Optional<TieredConsolidationException> find(String code);

    void save(TieredConsolidationException item);

    boolean remove(String code);

    List<TieredConsolidationException> list();
}
