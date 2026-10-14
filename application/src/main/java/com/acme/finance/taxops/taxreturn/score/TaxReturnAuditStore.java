package com.acme.finance.taxops.taxreturn.score;

import java.util.List;
import java.util.Optional;

/** Keeps tax return audits by code. */
public interface TaxReturnAuditStore {
    Optional<TaxReturnAudit> find(String code);

    void save(TaxReturnAudit item);

    boolean remove(String code);

    List<TaxReturnAudit> list();
}
