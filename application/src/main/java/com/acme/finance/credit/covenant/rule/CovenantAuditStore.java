package com.acme.finance.credit.covenant.rule;

import java.util.List;
import java.util.Optional;

/** Keeps covenant audits by code. */
public interface CovenantAuditStore {
    Optional<CovenantAudit> find(String code);

    void save(CovenantAudit item);

    boolean remove(String code);

    List<CovenantAudit> list();
}
