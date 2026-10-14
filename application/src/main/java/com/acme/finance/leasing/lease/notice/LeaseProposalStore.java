package com.acme.finance.leasing.lease.notice;

import java.util.List;
import java.util.Optional;

/** Keeps lease proposals by code. */
public interface LeaseProposalStore {
    Optional<LeaseProposal> find(String code);

    void save(LeaseProposal item);

    boolean remove(String code);

    List<LeaseProposal> list();
}
