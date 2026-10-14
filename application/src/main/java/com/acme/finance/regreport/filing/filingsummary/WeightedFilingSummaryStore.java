package com.acme.finance.regreport.filing.filingsummary;

import java.util.List;
import java.util.Optional;

/** Keeps weighted filing summaries by code. */
public interface WeightedFilingSummaryStore {
    Optional<WeightedFilingSummary> find(String code);

    void save(WeightedFilingSummary item);

    boolean remove(String code);

    List<WeightedFilingSummary> list();
}
