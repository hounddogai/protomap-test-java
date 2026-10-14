package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.List;
import java.util.Optional;

/** Keeps global renewal proposals by code. */
public interface GlobalRenewalProposalStore {
    Optional<GlobalRenewalProposal> find(String code);

    void save(GlobalRenewalProposal item);

    boolean remove(String code);

    List<GlobalRenewalProposal> list();
}
