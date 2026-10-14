package com.acme.finance.fpna.allocation.request;

import java.util.List;
import java.util.Optional;

/** Keeps pending allocation proposals by code. */
public interface PendingAllocationProposalStore {
    Optional<PendingAllocationProposal> find(String code);

    void save(PendingAllocationProposal item);

    boolean remove(String code);

    List<PendingAllocationProposal> list();
}
