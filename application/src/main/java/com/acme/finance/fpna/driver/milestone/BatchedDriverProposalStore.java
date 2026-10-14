package com.acme.finance.fpna.driver.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps batched driver proposals by code. */
public interface BatchedDriverProposalStore {
    Optional<BatchedDriverProposal> find(String code);

    void save(BatchedDriverProposal item);

    boolean remove(String code);

    List<BatchedDriverProposal> list();
}
