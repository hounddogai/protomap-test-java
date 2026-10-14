package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal spend limit batches by code. */
public interface SeasonalSpendLimitBatchStore {
    Optional<SeasonalSpendLimitBatch> find(String code);

    void save(SeasonalSpendLimitBatch item);

    boolean remove(String code);

    List<SeasonalSpendLimitBatch> list();
}
