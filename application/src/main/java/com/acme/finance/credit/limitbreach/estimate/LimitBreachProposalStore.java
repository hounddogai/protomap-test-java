package com.acme.finance.credit.limitbreach.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach proposals by code. */
public interface LimitBreachProposalStore {
    Optional<LimitBreachProposal> find(String code);

    void save(LimitBreachProposal item);

    boolean remove(String code);

    List<LimitBreachProposal> list();
}
