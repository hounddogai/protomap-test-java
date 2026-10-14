package com.acme.finance.taxops.taxlot.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot summaries by code. */
public interface TaxLotSummaryStore {
    Optional<TaxLotSummary> find(String code);

    void save(TaxLotSummary item);

    boolean remove(String code);

    List<TaxLotSummary> list();
}
