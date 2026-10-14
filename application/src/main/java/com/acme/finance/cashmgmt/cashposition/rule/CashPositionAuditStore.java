package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.List;
import java.util.Optional;

/** Keeps cash position audits by code. */
public interface CashPositionAuditStore {
    Optional<CashPositionAudit> find(String code);

    void save(CashPositionAudit item);

    boolean remove(String code);

    List<CashPositionAudit> list();
}
