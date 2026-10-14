package com.acme.finance.taxops.filing.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps filing audits by code. */
public interface FilingAuditStore {
    Optional<FilingAudit> find(String code);

    void save(FilingAudit item);

    boolean remove(String code);

    List<FilingAudit> list();
}
