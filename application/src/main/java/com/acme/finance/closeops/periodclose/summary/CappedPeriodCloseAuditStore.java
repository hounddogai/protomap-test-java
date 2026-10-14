package com.acme.finance.closeops.periodclose.summary;

import java.util.List;
import java.util.Optional;

/** Keeps capped period close audits by code. */
public interface CappedPeriodCloseAuditStore {
    Optional<CappedPeriodCloseAudit> find(String code);

    void save(CappedPeriodCloseAudit item);

    boolean remove(String code);

    List<CappedPeriodCloseAudit> list();
}
