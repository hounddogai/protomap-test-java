package com.acme.finance.closeops.journal.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps strict journal claims by code. */
public interface StrictJournalClaimStore {
    Optional<StrictJournalClaim> find(String code);

    void save(StrictJournalClaim item);

    boolean remove(String code);

    List<StrictJournalClaim> list();
}
