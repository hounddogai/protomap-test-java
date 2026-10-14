package com.acme.finance.regreport.statutoryreturn.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return summaries by code. */
public interface StatutoryReturnSummaryStore {
    Optional<StatutoryReturnSummary> find(String code);

    void save(StatutoryReturnSummary item);

    boolean remove(String code);

    List<StatutoryReturnSummary> list();
}
