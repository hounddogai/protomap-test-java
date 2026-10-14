package com.acme.finance.revrec.standaloneprice.digest;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price snapshots by code. */
public interface StandalonePriceSnapshotStore {
    Optional<StandalonePriceSnapshot> find(String code);

    void save(StandalonePriceSnapshot item);

    boolean remove(String code);

    List<StandalonePriceSnapshot> list();
}
