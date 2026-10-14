package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;
import java.util.Optional;

/** Keeps distribution entries by code. */
public interface DistributionEntryStore {
    Optional<DistributionEntry> find(String code);

    void save(DistributionEntry item);

    boolean remove(String code);

    List<DistributionEntry> list();
}
