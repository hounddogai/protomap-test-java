package com.acme.finance.investor.fund.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps fund snapshots by code. */
public interface FundSnapshotStore {
    Optional<FundSnapshot> find(String code);

    void save(FundSnapshot item);

    boolean remove(String code);

    List<FundSnapshot> list();
}
