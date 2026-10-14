package com.acme.finance.taxops.taxlot.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled tax lot checkpoints by code. */
public interface ScheduledTaxLotCheckpointStore {
    Optional<ScheduledTaxLotCheckpoint> find(String code);

    void save(ScheduledTaxLotCheckpoint item);

    boolean remove(String code);

    List<ScheduledTaxLotCheckpoint> list();
}
