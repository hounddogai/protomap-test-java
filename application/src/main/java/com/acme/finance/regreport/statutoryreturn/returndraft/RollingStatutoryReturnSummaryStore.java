package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.List;
import java.util.Optional;

/** Keeps rolling statutory return summaries by code. */
public interface RollingStatutoryReturnSummaryStore {
    Optional<RollingStatutoryReturnSummary> find(String code);

    void save(RollingStatutoryReturnSummary item);

    boolean remove(String code);

    List<RollingStatutoryReturnSummary> list();
}
