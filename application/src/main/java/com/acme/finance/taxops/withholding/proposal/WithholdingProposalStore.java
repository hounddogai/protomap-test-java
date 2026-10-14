package com.acme.finance.taxops.withholding.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps withholding proposals by code. */
public interface WithholdingProposalStore {
    Optional<WithholdingProposal> find(String code);

    void save(WithholdingProposal item);

    boolean remove(String code);

    List<WithholdingProposal> list();
}
