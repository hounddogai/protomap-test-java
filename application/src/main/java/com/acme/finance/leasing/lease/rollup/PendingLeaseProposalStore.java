package com.acme.finance.leasing.lease.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps pending lease proposals by code. */
public interface PendingLeaseProposalStore {
    Optional<PendingLeaseProposal> find(String code);

    void save(PendingLeaseProposal item);

    boolean remove(String code);

    List<PendingLeaseProposal> list();
}
