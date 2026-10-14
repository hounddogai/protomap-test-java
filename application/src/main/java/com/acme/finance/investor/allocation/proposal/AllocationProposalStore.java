package com.acme.finance.investor.allocation.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps allocation proposals by code. */
public interface AllocationProposalStore {
    Optional<AllocationProposal> find(String code);

    void save(AllocationProposal item);

    boolean remove(String code);

    List<AllocationProposal> list();
}
