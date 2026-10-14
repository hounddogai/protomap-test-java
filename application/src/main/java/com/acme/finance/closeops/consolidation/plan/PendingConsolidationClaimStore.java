package com.acme.finance.closeops.consolidation.plan;

import java.util.List;
import java.util.Optional;

/** Keeps pending consolidation claims by code. */
public interface PendingConsolidationClaimStore {
    Optional<PendingConsolidationClaim> find(String code);

    void save(PendingConsolidationClaim item);

    boolean remove(String code);

    List<PendingConsolidationClaim> list();
}
