package com.acme.finance.investor.commitment.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps pending commitment windows by code. */
public interface PendingCommitmentWindowStore {
    Optional<PendingCommitmentWindow> find(String code);

    void save(PendingCommitmentWindow item);

    boolean remove(String code);

    List<PendingCommitmentWindow> list();
}
