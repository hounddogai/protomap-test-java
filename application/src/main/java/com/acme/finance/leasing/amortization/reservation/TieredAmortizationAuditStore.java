package com.acme.finance.leasing.amortization.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps tiered amortization audits by code. */
public interface TieredAmortizationAuditStore {
    Optional<TieredAmortizationAudit> find(String code);

    void save(TieredAmortizationAudit item);

    boolean remove(String code);

    List<TieredAmortizationAudit> list();
}
