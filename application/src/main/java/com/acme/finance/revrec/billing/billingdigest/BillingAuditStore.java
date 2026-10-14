package com.acme.finance.revrec.billing.billingdigest;

import java.util.List;
import java.util.Optional;

/** Keeps billing audits by code. */
public interface BillingAuditStore {
    Optional<BillingAudit> find(String code);

    void save(BillingAudit item);

    boolean remove(String code);

    List<BillingAudit> list();
}
