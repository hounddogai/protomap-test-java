package com.acme.finance.closeops.consolidation.quota;

import java.util.List;
import java.util.Optional;

/** Keeps consolidation quotas by code. */
public interface ConsolidationQuotaStore {
    Optional<ConsolidationQuota> find(String code);

    void save(ConsolidationQuota item);

    boolean remove(String code);

    List<ConsolidationQuota> list();
}
