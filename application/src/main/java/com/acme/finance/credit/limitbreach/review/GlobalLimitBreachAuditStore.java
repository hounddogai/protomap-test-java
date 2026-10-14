package com.acme.finance.credit.limitbreach.review;

import java.util.List;
import java.util.Optional;

/** Keeps global limit breach audits by code. */
public interface GlobalLimitBreachAuditStore {
    Optional<GlobalLimitBreachAudit> find(String code);

    void save(GlobalLimitBreachAudit item);

    boolean remove(String code);

    List<GlobalLimitBreachAudit> list();
}
