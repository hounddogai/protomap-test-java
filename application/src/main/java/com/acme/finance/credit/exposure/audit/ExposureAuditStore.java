package com.acme.finance.credit.exposure.audit;

import java.util.List;
import java.util.Optional;

/** Keeps exposure audits by code. */
public interface ExposureAuditStore {
    Optional<ExposureAudit> find(String code);

    void save(ExposureAudit item);

    boolean remove(String code);

    List<ExposureAudit> list();
}
