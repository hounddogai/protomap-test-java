package com.acme.finance.closeops.journal.quota;

import java.util.List;
import java.util.Optional;

/** Keeps journal quotas by code. */
public interface JournalQuotaStore {
    Optional<JournalQuota> find(String code);

    void save(JournalQuota item);

    boolean remove(String code);

    List<JournalQuota> list();
}
