package com.acme.finance.investor.distribution.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps distribution records by code. */
public interface DistributionRecordStore {
    Optional<DistributionRecord> find(String code);

    void save(DistributionRecord item);

    boolean remove(String code);

    List<DistributionRecord> list();
}
