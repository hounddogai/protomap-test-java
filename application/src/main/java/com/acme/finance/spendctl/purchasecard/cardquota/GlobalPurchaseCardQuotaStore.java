package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;
import java.util.Optional;

/** Keeps global purchase card quotas by code. */
public interface GlobalPurchaseCardQuotaStore {
    Optional<GlobalPurchaseCardQuota> find(String code);

    void save(GlobalPurchaseCardQuota item);

    boolean remove(String code);

    List<GlobalPurchaseCardQuota> list();
}
