package com.acme.finance.investor.distribution.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal distribution snapshots by code. */
public interface SeasonalDistributionSnapshotStore {
    Optional<SeasonalDistributionSnapshot> find(String code);

    void save(SeasonalDistributionSnapshot item);

    boolean remove(String code);

    List<SeasonalDistributionSnapshot> list();
}
