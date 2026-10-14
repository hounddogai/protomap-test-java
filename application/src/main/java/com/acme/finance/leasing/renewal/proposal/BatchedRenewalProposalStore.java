package com.acme.finance.leasing.renewal.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps batched renewal proposals by code. */
public interface BatchedRenewalProposalStore {
    Optional<BatchedRenewalProposal> find(String code);

    void save(BatchedRenewalProposal item);

    boolean remove(String code);

    List<BatchedRenewalProposal> list();
}
