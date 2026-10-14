package com.acme.finance.credit.creditline.quota;

import java.util.List;
import java.util.Optional;

/** Keeps pending credit line quotas by code. */
public interface PendingCreditLineQuotaStore {
    Optional<PendingCreditLineQuota> find(String code);

    void save(PendingCreditLineQuota item);

    boolean remove(String code);

    List<PendingCreditLineQuota> list();
}
