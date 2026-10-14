package com.acme.finance.spendctl.policybreach.audit;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach audits by code. */
public interface PolicyBreachAuditStore {
    Optional<PolicyBreachAudit> find(String code);

    void save(PolicyBreachAudit item);

    boolean remove(String code);

    List<PolicyBreachAudit> list();
}
