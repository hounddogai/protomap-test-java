package com.acme.finance.revrec.contract.variance;

import java.util.List;
import java.util.Optional;

/** Keeps contract checkpoints by code. */
public interface ContractCheckpointStore {
    Optional<ContractCheckpoint> find(String code);

    void save(ContractCheckpoint item);

    boolean remove(String code);

    List<ContractCheckpoint> list();
}
