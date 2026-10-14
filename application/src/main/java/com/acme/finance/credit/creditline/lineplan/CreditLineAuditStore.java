package com.acme.finance.credit.creditline.lineplan;

import java.util.List;
import java.util.Optional;

/** Keeps credit line audits by code. */
public interface CreditLineAuditStore {
    Optional<CreditLineAudit> find(String code);

    void save(CreditLineAudit item);

    boolean remove(String code);

    List<CreditLineAudit> list();
}
