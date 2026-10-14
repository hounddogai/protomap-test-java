package com.acme.finance.closeops.journal.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps journal proposals by code. */
public interface JournalProposalStore {
    Optional<JournalProposal> find(String code);

    void save(JournalProposal item);

    boolean remove(String code);

    List<JournalProposal> list();
}
