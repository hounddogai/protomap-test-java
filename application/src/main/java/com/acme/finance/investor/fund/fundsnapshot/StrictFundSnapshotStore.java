package com.acme.finance.investor.fund.fundsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps strict fund snapshots by code. */
public interface StrictFundSnapshotStore {
    Optional<StrictFundSnapshot> find(String code);

    void save(StrictFundSnapshot item);

    boolean remove(String code);

    List<StrictFundSnapshot> list();
}
