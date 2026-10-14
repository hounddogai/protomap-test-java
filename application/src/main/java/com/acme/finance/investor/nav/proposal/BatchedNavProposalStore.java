package com.acme.finance.investor.nav.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps batched nav proposals by code. */
public interface BatchedNavProposalStore {
    Optional<BatchedNavProposal> find(String code);

    void save(BatchedNavProposal item);

    boolean remove(String code);

    List<BatchedNavProposal> list();
}
