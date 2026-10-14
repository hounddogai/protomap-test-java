package com.acme.finance.investor.fund.variance;

import java.util.List;
import java.util.Optional;

/** Keeps rolling fund snapshots by code. */
public interface RollingFundSnapshotStore {
    Optional<RollingFundSnapshot> find(String code);

    void save(RollingFundSnapshot item);

    boolean remove(String code);

    List<RollingFundSnapshot> list();
}
