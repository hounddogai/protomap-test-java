package com.acme.finance.spendctl.spendlimit.notice;

import java.util.List;
import java.util.Optional;

/** Keeps default spend limit quotas by code. */
public interface DefaultSpendLimitQuotaStore {
    Optional<DefaultSpendLimitQuota> find(String code);

    void save(DefaultSpendLimitQuota item);

    boolean remove(String code);

    List<DefaultSpendLimitQuota> list();
}
