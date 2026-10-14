package com.acme.finance.cashmgmt.pool.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps pool audits by code. */
public interface PoolAuditStore {
    Optional<PoolAudit> find(String code);

    void save(PoolAudit item);

    boolean remove(String code);

    List<PoolAudit> list();
}
