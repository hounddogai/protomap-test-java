package com.acme.finance.closeops.journal.preference;

import java.util.List;
import java.util.Optional;

/** Keeps fallback journal policies by code. */
public interface FallbackJournalPolicyStore {
    Optional<FallbackJournalPolicy> find(String code);

    void save(FallbackJournalPolicy item);

    boolean remove(String code);

    List<FallbackJournalPolicy> list();
}
