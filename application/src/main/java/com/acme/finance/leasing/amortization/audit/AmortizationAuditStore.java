package com.acme.finance.leasing.amortization.audit;

import java.util.List;
import java.util.Optional;

/** Keeps amortization audits by code. */
public interface AmortizationAuditStore {
    Optional<AmortizationAudit> find(String code);

    void save(AmortizationAudit item);

    boolean remove(String code);

    List<AmortizationAudit> list();
}
