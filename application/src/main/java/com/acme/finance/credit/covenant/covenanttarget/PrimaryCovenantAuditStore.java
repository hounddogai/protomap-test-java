package com.acme.finance.credit.covenant.covenanttarget;

import java.util.List;
import java.util.Optional;

/** Keeps primary covenant audits by code. */
public interface PrimaryCovenantAuditStore {
    Optional<PrimaryCovenantAudit> find(String code);

    void save(PrimaryCovenantAudit item);

    boolean remove(String code);

    List<PrimaryCovenantAudit> list();
}
