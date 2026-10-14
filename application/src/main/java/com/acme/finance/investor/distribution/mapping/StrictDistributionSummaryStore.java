package com.acme.finance.investor.distribution.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps strict distribution summaries by code. */
public interface StrictDistributionSummaryStore {
    Optional<StrictDistributionSummary> find(String code);

    void save(StrictDistributionSummary item);

    boolean remove(String code);

    List<StrictDistributionSummary> list();
}
