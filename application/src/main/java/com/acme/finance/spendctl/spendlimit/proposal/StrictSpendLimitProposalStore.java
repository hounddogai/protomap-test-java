package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps strict spend limit proposals by code. */
public interface StrictSpendLimitProposalStore {
    Optional<StrictSpendLimitProposal> find(String code);

    void save(StrictSpendLimitProposal item);

    boolean remove(String code);

    List<StrictSpendLimitProposal> list();
}
