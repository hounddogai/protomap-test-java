package com.acme.finance.taxops.taxreturn.audit;

import java.util.List;
import java.util.Optional;

/** Keeps strict tax return audits by code. */
public interface StrictTaxReturnAuditStore {
    Optional<StrictTaxReturnAudit> find(String code);

    void save(StrictTaxReturnAudit item);

    boolean remove(String code);

    List<StrictTaxReturnAudit> list();
}
