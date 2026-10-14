package com.acme.finance.fpna.headcountplan.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan audits by code. */
public interface HeadcountPlanAuditStore {
    Optional<HeadcountPlanAudit> find(String code);

    void save(HeadcountPlanAudit item);

    boolean remove(String code);

    List<HeadcountPlanAudit> list();
}
