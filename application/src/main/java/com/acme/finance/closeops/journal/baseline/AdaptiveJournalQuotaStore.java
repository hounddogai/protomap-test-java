package com.acme.finance.closeops.journal.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive journal quotas by code. */
public interface AdaptiveJournalQuotaStore {
    Optional<AdaptiveJournalQuota> find(String code);

    void save(AdaptiveJournalQuota item);

    boolean remove(String code);

    List<AdaptiveJournalQuota> list();
}
