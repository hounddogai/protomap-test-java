package com.acme.finance.investor.fund.summary;

import java.util.List;
import java.util.Optional;

/** Keeps fund proposals by code. */
public interface FundProposalStore {
    Optional<FundProposal> find(String code);

    void save(FundProposal item);

    boolean remove(String code);

    List<FundProposal> list();
}
