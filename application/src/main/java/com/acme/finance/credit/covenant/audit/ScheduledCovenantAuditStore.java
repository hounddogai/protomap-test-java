package com.acme.finance.credit.covenant.audit;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled covenant audits by code. */
public interface ScheduledCovenantAuditStore {
    Optional<ScheduledCovenantAudit> find(String code);

    void save(ScheduledCovenantAudit item);

    boolean remove(String code);

    List<ScheduledCovenantAudit> list();
}
