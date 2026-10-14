package com.acme.finance.spendctl.purchasecard.quota;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card quotas by code. */
public interface PurchaseCardQuotaStore {
    Optional<PurchaseCardQuota> find(String code);

    void save(PurchaseCardQuota item);

    boolean remove(String code);

    List<PurchaseCardQuota> list();
}
