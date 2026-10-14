package com.acme.finance.closeops.consolidation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation claims by code. */
public interface ConsolidationClaimStore {
    Optional<ConsolidationClaim> find(String code);

    void save(ConsolidationClaim item);

    boolean remove(String code);

    List<ConsolidationClaim> list();
}
