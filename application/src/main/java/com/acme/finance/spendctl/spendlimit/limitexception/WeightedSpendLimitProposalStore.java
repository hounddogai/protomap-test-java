package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.List;
import java.util.Optional;

/** Keeps weighted spend limit proposals by code. */
public interface WeightedSpendLimitProposalStore {
    Optional<WeightedSpendLimitProposal> find(String code);

    void save(WeightedSpendLimitProposal item);

    boolean remove(String code);

    List<WeightedSpendLimitProposal> list();
}
