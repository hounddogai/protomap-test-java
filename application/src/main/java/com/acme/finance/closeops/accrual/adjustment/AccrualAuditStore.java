package com.acme.finance.closeops.accrual.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps accrual audits by code. */
public interface AccrualAuditStore {
    Optional<AccrualAudit> find(String code);

    void save(AccrualAudit item);

    boolean remove(String code);

    List<AccrualAudit> list();
}
