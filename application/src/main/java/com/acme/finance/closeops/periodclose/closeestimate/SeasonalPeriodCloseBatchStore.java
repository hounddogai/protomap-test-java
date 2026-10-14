package com.acme.finance.closeops.periodclose.closeestimate;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal period close batches by code. */
public interface SeasonalPeriodCloseBatchStore {
    Optional<SeasonalPeriodCloseBatch> find(String code);

    void save(SeasonalPeriodCloseBatch item);

    boolean remove(String code);

    List<SeasonalPeriodCloseBatch> list();
}
