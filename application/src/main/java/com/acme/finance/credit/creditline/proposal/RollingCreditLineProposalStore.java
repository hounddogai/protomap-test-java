package com.acme.finance.credit.creditline.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps rolling credit line proposals by code. */
public interface RollingCreditLineProposalStore {
    Optional<RollingCreditLineProposal> find(String code);

    void save(RollingCreditLineProposal item);

    boolean remove(String code);

    List<RollingCreditLineProposal> list();
}
