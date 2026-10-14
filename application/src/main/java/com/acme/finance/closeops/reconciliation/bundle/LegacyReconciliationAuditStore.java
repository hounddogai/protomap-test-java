package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps legacy reconciliation audits by code. */
public interface LegacyReconciliationAuditStore {
    Optional<LegacyReconciliationAudit> find(String code);

    void save(LegacyReconciliationAudit item);

    boolean remove(String code);

    List<LegacyReconciliationAudit> list();
}
