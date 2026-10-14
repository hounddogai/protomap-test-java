package com.acme.finance.revrec.deferral.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps deferral proposals by code. */
public interface DeferralProposalStore {
    Optional<DeferralProposal> find(String code);

    void save(DeferralProposal item);

    boolean remove(String code);

    List<DeferralProposal> list();
}
