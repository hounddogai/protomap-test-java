package com.acme.finance.closeops.consolidation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled consolidation quotas by code. */
public interface ScheduledConsolidationQuotaStore {
    Optional<ScheduledConsolidationQuota> find(String code);

    void save(ScheduledConsolidationQuota item);

    boolean remove(String code);

    List<ScheduledConsolidationQuota> list();
}
