package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.List;
import java.util.Optional;

/** Keeps fallback receipt quotas by code. */
public interface FallbackReceiptQuotaStore {
    Optional<FallbackReceiptQuota> find(String code);

    void save(FallbackReceiptQuota item);

    boolean remove(String code);

    List<FallbackReceiptQuota> list();
}
