package com.acme.finance.fpna.planversion.versionrollup;

import java.util.List;
import java.util.Optional;

/** Keeps plan version audits by code. */
public interface PlanVersionAuditStore {
    Optional<PlanVersionAudit> find(String code);

    void save(PlanVersionAudit item);

    boolean remove(String code);

    List<PlanVersionAudit> list();
}
