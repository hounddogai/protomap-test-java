package com.acme.finance.closeops.consolidation.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps global consolidation claims by code. */
public interface GlobalConsolidationClaimStore {
    Optional<GlobalConsolidationClaim> find(String code);

    void save(GlobalConsolidationClaim item);

    boolean remove(String code);

    List<GlobalConsolidationClaim> list();
}
