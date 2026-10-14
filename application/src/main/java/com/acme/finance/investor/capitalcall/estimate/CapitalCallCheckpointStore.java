package com.acme.finance.investor.capitalcall.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps capital call checkpoints by code. */
public interface CapitalCallCheckpointStore {
    Optional<CapitalCallCheckpoint> find(String code);

    void save(CapitalCallCheckpoint item);

    boolean remove(String code);

    List<CapitalCallCheckpoint> list();
}
