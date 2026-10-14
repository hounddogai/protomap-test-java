package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled consolidation claims by code. */
public interface ScheduledConsolidationClaimStore {
    Optional<ScheduledConsolidationClaim> find(String code);

    void save(ScheduledConsolidationClaim item);

    boolean remove(String code);

    List<ScheduledConsolidationClaim> list();
}
