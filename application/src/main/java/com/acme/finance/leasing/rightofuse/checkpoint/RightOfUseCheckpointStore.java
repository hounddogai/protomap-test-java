package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps right of use checkpoints by code. */
public interface RightOfUseCheckpointStore {
    Optional<RightOfUseCheckpoint> find(String code);

    void save(RightOfUseCheckpoint item);

    boolean remove(String code);

    List<RightOfUseCheckpoint> list();
}
