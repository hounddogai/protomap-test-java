package com.acme.finance.closeops.accrual.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps weighted accrual audits by code. */
public interface WeightedAccrualAuditStore {
    Optional<WeightedAccrualAudit> find(String code);

    void save(WeightedAccrualAudit item);

    boolean remove(String code);

    List<WeightedAccrualAudit> list();
}
