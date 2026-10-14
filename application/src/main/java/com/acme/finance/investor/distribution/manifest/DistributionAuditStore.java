package com.acme.finance.investor.distribution.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps distribution audits by code. */
public interface DistributionAuditStore {
    Optional<DistributionAudit> find(String code);

    void save(DistributionAudit item);

    boolean remove(String code);

    List<DistributionAudit> list();
}
