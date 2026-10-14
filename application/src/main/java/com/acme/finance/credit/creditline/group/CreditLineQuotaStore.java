package com.acme.finance.credit.creditline.group;

import java.util.List;
import java.util.Optional;

/** Keeps credit line quotas by code. */
public interface CreditLineQuotaStore {
    Optional<CreditLineQuota> find(String code);

    void save(CreditLineQuota item);

    boolean remove(String code);

    List<CreditLineQuota> list();
}
