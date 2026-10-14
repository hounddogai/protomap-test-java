package com.acme.finance.regreport.filing.summary;

import java.util.List;
import java.util.Optional;

/** Keeps filing summaries by code. */
public interface FilingSummaryStore {
    Optional<FilingSummary> find(String code);

    void save(FilingSummary item);

    boolean remove(String code);

    List<FilingSummary> list();
}
