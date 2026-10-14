package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled reconciliation audits by code. */
public interface ScheduledReconciliationAuditStore {
    Optional<ScheduledReconciliationAudit> find(String code);

    void save(ScheduledReconciliationAudit item);

    boolean remove(String code);

    List<ScheduledReconciliationAudit> list();
}
