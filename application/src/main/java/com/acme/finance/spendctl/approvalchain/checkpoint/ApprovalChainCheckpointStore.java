package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps approval chain checkpoints by code. */
public interface ApprovalChainCheckpointStore {
    Optional<ApprovalChainCheckpoint> find(String code);

    void save(ApprovalChainCheckpoint item);

    boolean remove(String code);

    List<ApprovalChainCheckpoint> list();
}
