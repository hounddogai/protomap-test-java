package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;
import java.util.Optional;

/** Keeps cash position quotas by code. */
public interface CashPositionQuotaStore {
    Optional<CashPositionQuota> find(String code);

    void save(CashPositionQuota item);

    boolean remove(String code);

    List<CashPositionQuota> list();
}
