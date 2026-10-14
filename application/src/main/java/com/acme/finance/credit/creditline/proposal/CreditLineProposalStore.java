package com.acme.finance.credit.creditline.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps credit line proposals by code. */
public interface CreditLineProposalStore {
    Optional<CreditLineProposal> find(String code);

    void save(CreditLineProposal item);

    boolean remove(String code);

    List<CreditLineProposal> list();
}
