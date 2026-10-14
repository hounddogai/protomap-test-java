package com.acme.finance.closeops.journal.audit;

import java.util.List;
import java.util.Optional;

/** Keeps weighted journal audits by code. */
public interface WeightedJournalAuditStore {
    Optional<WeightedJournalAudit> find(String code);

    void save(WeightedJournalAudit item);

    boolean remove(String code);

    List<WeightedJournalAudit> list();
}
