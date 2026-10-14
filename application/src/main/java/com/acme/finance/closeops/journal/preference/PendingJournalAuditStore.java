package com.acme.finance.closeops.journal.preference;

import java.util.List;
import java.util.Optional;

/** Keeps pending journal audits by code. */
public interface PendingJournalAuditStore {
    Optional<PendingJournalAudit> find(String code);

    void save(PendingJournalAudit item);

    boolean remove(String code);

    List<PendingJournalAudit> list();
}
