package com.acme.finance.closeops.accrual.summary;

import java.util.List;
import java.util.Optional;

/** Keeps strict accrual summaries by code. */
public interface StrictAccrualSummaryStore {
    Optional<StrictAccrualSummary> find(String code);

    void save(StrictAccrualSummary item);

    boolean remove(String code);

    List<StrictAccrualSummary> list();
}
