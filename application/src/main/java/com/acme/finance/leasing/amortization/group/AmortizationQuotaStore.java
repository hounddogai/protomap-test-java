package com.acme.finance.leasing.amortization.group;

import java.util.List;
import java.util.Optional;

/** Keeps amortization quotas by code. */
public interface AmortizationQuotaStore {
    Optional<AmortizationQuota> find(String code);

    void save(AmortizationQuota item);

    boolean remove(String code);

    List<AmortizationQuota> list();
}
