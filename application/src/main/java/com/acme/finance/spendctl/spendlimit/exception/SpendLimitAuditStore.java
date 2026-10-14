package com.acme.finance.spendctl.spendlimit.exception;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit audits by code. */
public interface SpendLimitAuditStore {
    Optional<SpendLimitAudit> find(String code);

    void save(SpendLimitAudit item);

    boolean remove(String code);

    List<SpendLimitAudit> list();
}
