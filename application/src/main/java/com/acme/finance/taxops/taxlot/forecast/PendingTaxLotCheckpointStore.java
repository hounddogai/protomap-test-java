package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps pending tax lot checkpoints by code. */
public interface PendingTaxLotCheckpointStore {
    Optional<PendingTaxLotCheckpoint> find(String code);

    void save(PendingTaxLotCheckpoint item);

    boolean remove(String code);

    List<PendingTaxLotCheckpoint> list();
}
