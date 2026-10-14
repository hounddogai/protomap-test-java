package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled tax return proposals by code. */
public interface ScheduledTaxReturnProposalStore {
    Optional<ScheduledTaxReturnProposal> find(String code);

    void save(ScheduledTaxReturnProposal item);

    boolean remove(String code);

    List<ScheduledTaxReturnProposal> list();
}
