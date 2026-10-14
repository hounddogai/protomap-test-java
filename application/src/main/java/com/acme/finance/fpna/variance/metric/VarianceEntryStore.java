package com.acme.finance.fpna.variance.metric;

import java.util.List;
import java.util.Optional;

/** Keeps variance entries by code. */
public interface VarianceEntryStore {
    Optional<VarianceEntry> find(String code);

    void save(VarianceEntry item);

    boolean remove(String code);

    List<VarianceEntry> list();
}
