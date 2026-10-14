package com.acme.finance.revrec.billing.template;

import java.util.List;
import java.util.Optional;

/** Keeps billing proposals by code. */
public interface BillingProposalStore {
    Optional<BillingProposal> find(String code);

    void save(BillingProposal item);

    boolean remove(String code);

    List<BillingProposal> list();
}
