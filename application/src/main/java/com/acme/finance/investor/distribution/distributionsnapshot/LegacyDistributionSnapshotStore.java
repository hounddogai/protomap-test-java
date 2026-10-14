package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps legacy distribution snapshots by code. */
public interface LegacyDistributionSnapshotStore {
    Optional<LegacyDistributionSnapshot> find(String code);

    void save(LegacyDistributionSnapshot item);

    boolean remove(String code);

    List<LegacyDistributionSnapshot> list();
}
