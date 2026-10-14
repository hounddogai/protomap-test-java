package com.acme.finance.revrec.standaloneprice.preference;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price summaries by code. */
public interface StandalonePriceSummaryStore {
    Optional<StandalonePriceSummary> find(String code);

    void save(StandalonePriceSummary item);

    boolean remove(String code);

    List<StandalonePriceSummary> list();
}
