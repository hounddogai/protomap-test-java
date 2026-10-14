package com.acme.finance.closeops.journal.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive journal audits by code. */
public interface AdaptiveJournalAuditStore {
    Optional<AdaptiveJournalAudit> find(String code);

    void save(AdaptiveJournalAudit item);

    boolean remove(String code);

    List<AdaptiveJournalAudit> list();
}
