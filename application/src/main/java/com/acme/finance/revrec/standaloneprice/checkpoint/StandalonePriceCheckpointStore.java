package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps standalone price checkpoints by code. */
public interface StandalonePriceCheckpointStore {
    Optional<StandalonePriceCheckpoint> find(String code);

    void save(StandalonePriceCheckpoint item);

    boolean remove(String code);

    List<StandalonePriceCheckpoint> list();
}
