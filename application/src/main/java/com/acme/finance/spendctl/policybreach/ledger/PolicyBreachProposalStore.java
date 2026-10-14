package com.acme.finance.spendctl.policybreach.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach proposals by code. */
public interface PolicyBreachProposalStore {
    Optional<PolicyBreachProposal> find(String code);

    void save(PolicyBreachProposal item);

    boolean remove(String code);

    List<PolicyBreachProposal> list();
}
