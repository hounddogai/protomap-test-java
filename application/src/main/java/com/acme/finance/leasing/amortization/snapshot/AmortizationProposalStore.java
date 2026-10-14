package com.acme.finance.leasing.amortization.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps amortization proposals by code. */
public interface AmortizationProposalStore {
    Optional<AmortizationProposal> find(String code);

    void save(AmortizationProposal item);

    boolean remove(String code);

    List<AmortizationProposal> list();
}
