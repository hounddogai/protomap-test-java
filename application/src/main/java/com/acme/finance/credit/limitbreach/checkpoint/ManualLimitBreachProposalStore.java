package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps manual limit breach proposals by code. */
public interface ManualLimitBreachProposalStore {
    Optional<ManualLimitBreachProposal> find(String code);

    void save(ManualLimitBreachProposal item);

    boolean remove(String code);

    List<ManualLimitBreachProposal> list();
}
