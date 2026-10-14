package com.acme.finance.investor.fund.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps primary fund proposals by code. */
public interface PrimaryFundProposalStore {
    Optional<PrimaryFundProposal> find(String code);

    void save(PrimaryFundProposal item);

    boolean remove(String code);

    List<PrimaryFundProposal> list();
}
