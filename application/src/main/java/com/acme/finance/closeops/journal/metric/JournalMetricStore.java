package com.acme.finance.closeops.journal.metric;

import java.util.List;
import java.util.Optional;

/** Keeps journal metrics by code. */
public interface JournalMetricStore {
    Optional<JournalMetric> find(String code);

    void save(JournalMetric item);

    boolean remove(String code);

    List<JournalMetric> list();
}
