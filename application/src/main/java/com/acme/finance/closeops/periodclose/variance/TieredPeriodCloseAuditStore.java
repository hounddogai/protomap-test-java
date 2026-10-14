package com.acme.finance.closeops.periodclose.variance;

import java.util.List;
import java.util.Optional;

/** Keeps tiered period close audits by code. */
public interface TieredPeriodCloseAuditStore {
    Optional<TieredPeriodCloseAudit> find(String code);

    void save(TieredPeriodCloseAudit item);

    boolean remove(String code);

    List<TieredPeriodCloseAudit> list();
}
