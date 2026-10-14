package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps primary spend limit quotas by code. */
public interface PrimarySpendLimitQuotaStore {
    Optional<PrimarySpendLimitQuota> find(String code);

    void save(PrimarySpendLimitQuota item);

    boolean remove(String code);

    List<PrimarySpendLimitQuota> list();
}
