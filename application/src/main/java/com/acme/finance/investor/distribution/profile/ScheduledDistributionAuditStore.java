package com.acme.finance.investor.distribution.profile;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled distribution audits by code. */
public interface ScheduledDistributionAuditStore {
    Optional<ScheduledDistributionAudit> find(String code);

    void save(ScheduledDistributionAudit item);

    boolean remove(String code);

    List<ScheduledDistributionAudit> list();
}
