package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps tax lot checkpoints by code. */
public interface TaxLotCheckpointStore {
    Optional<TaxLotCheckpoint> find(String code);

    void save(TaxLotCheckpoint item);

    boolean remove(String code);

    List<TaxLotCheckpoint> list();
}
