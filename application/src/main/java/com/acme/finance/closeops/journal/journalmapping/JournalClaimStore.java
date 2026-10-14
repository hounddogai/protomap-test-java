package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;
import java.util.Optional;

/** Keeps journal claims by code. */
public interface JournalClaimStore {
    Optional<JournalClaim> find(String code);

    void save(JournalClaim item);

    boolean remove(String code);

    List<JournalClaim> list();
}
