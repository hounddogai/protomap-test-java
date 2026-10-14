package com.acme.finance.regreport.statutoryreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return audits by code. */
public interface StatutoryReturnAuditStore {
    Optional<StatutoryReturnAudit> find(String code);

    void save(StatutoryReturnAudit item);

    boolean remove(String code);

    List<StatutoryReturnAudit> list();
}
