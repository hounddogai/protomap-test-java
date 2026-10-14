package com.acme.finance.fpna.variance.notice;

import java.util.List;
import java.util.Optional;

/** Keeps default variance entries by code. */
public interface DefaultVarianceEntryStore {
    Optional<DefaultVarianceEntry> find(String code);

    void save(DefaultVarianceEntry item);

    boolean remove(String code);

    List<DefaultVarianceEntry> list();
}
