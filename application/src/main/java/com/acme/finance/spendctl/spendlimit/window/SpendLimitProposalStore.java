package com.acme.finance.spendctl.spendlimit.window;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit proposals by code. */
public interface SpendLimitProposalStore {
    Optional<SpendLimitProposal> find(String code);

    void save(SpendLimitProposal item);

    boolean remove(String code);

    List<SpendLimitProposal> list();
}
