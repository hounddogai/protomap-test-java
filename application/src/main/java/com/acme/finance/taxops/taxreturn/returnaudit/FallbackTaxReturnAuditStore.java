package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.List;
import java.util.Optional;

/** Keeps fallback tax return audits by code. */
public interface FallbackTaxReturnAuditStore {
    Optional<FallbackTaxReturnAudit> find(String code);

    void save(FallbackTaxReturnAudit item);

    boolean remove(String code);

    List<FallbackTaxReturnAudit> list();
}
